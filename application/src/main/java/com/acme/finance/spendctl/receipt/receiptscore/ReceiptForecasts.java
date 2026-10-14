package com.acme.finance.spendctl.receipt.receiptscore;

public final class ReceiptForecasts {
    private ReceiptForecasts() {}

    /** Starts a receipt forecast in status proposed. */
    public static ReceiptForecast newReceiptForecast(String code, String title) {
        return new ReceiptForecast(code, title, "", "", 0.0, 0, ReceiptForecastStatus.PROPOSED);
    }
}
