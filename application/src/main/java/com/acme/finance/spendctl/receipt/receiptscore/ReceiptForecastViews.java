package com.acme.finance.spendctl.receipt.receiptscore;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReceiptForecastViews {
    private ReceiptForecastViews() {}

    public static ReceiptForecastView toReceiptForecastView(ReceiptForecast item) {
        return new ReceiptForecastView(
                item.getCode(),
                item.getTitle(),
                item.getNotes(),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getTenorDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReceiptForecastView> toReceiptForecastViews(List<ReceiptForecast> items) {
        List<ReceiptForecastView> views = new ArrayList<>();
        for (ReceiptForecast item : items) {
            views.add(toReceiptForecastView(item));
        }
        return views;
    }

    public static double sumReceiptForecastView(ReceiptForecastView view) {
        double parsedScore = Double.parseDouble(view.score());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return parsedScore + (double) parsedTenorDays;
    }
}
