package com.acme.finance.revrec.performanceobligation.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientPerformanceObligationLedgerViews {
    private LenientPerformanceObligationLedgerViews() {}

    public static LenientPerformanceObligationLedgerView toLenientPerformanceObligationLedgerView(LenientPerformanceObligationLedger item) {
        return new LenientPerformanceObligationLedgerView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getExpiresAt()),
                item.getSource(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientPerformanceObligationLedgerView> toLenientPerformanceObligationLedgerViews(List<LenientPerformanceObligationLedger> items) {
        List<LenientPerformanceObligationLedgerView> views = new ArrayList<>();
        for (LenientPerformanceObligationLedger item : items) {
            views.add(toLenientPerformanceObligationLedgerView(item));
        }
        return views;
    }

    public static double sumLenientPerformanceObligationLedgerView(LenientPerformanceObligationLedgerView view) {
        double parsedScore = Double.parseDouble(view.scoreText());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        double parsedAmount = Double.parseDouble(view.amountText());
        return parsedScore + (double) parsedExpiresAt + parsedAmount;
    }
}
