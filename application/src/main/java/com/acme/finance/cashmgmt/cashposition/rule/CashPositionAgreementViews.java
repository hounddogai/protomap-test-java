package com.acme.finance.cashmgmt.cashposition.rule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CashPositionAgreementViews {
    private CashPositionAgreementViews() {}

    public static CashPositionAgreementView toCashPositionAgreementView(CashPositionAgreement item) {
        return new CashPositionAgreementView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getTimezone(),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CashPositionAgreementView> toCashPositionAgreementViews(List<CashPositionAgreement> items) {
        List<CashPositionAgreementView> views = new ArrayList<>();
        for (CashPositionAgreement item : items) {
            views.add(toCashPositionAgreementView(item));
        }
        return views;
    }

    public static double sumCashPositionAgreementView(CashPositionAgreementView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedWeight = Double.parseDouble(view.weight());
        return (double) parsedRetries + parsedFxRate + parsedWeight;
    }
}
