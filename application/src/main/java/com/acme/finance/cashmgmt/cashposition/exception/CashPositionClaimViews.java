package com.acme.finance.cashmgmt.cashposition.exception;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CashPositionClaimViews {
    private CashPositionClaimViews() {}

    public static CashPositionClaimView toCashPositionClaimView(CashPositionClaim item) {
        return new CashPositionClaimView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CashPositionClaimView> toCashPositionClaimViews(List<CashPositionClaim> items) {
        List<CashPositionClaimView> views = new ArrayList<>();
        for (CashPositionClaim item : items) {
            views.add(toCashPositionClaimView(item));
        }
        return views;
    }

    public static double sumCashPositionClaimView(CashPositionClaimView view) {
        double parsedExposure = Double.parseDouble(view.exposureText());
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedExposure + parsedDiscount + parsedAmount;
    }
}
