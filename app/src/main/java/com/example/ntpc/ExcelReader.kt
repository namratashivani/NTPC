package com.example.ntpc

import android.content.Context
import android.util.Log
import org.apache.poi.ss.usermodel.WorkbookFactory

object ExcelReader {
    fun readExcel(context: Context): List<String> {
        val result = mutableListOf<String>()
        try {
            // Ensure the filename exactly matches the file in the assets folder
            context.assets.open("Project-Material Master.xlsx").use { inputStream ->
                val workbook = WorkbookFactory.create(inputStream)
                val sheet = workbook.getSheetAt(0)

                 for (row in sheet) {
                    val rowData = row.joinToString(" | ") { cell ->
                        cell.toString()
                    }
                    result.add(rowData)
                }

                workbook.close()
            }
        } catch (e: Exception) {
            Log.e("ExcelReader", "Error reading Excel: ${e.message}", e)
            result.add("Error reading Excel: ${e.message}")
        }
        return result
    }
}
