package com.acme.finance.leasing.amortization.notice;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientAmortizationLedgerViews {
    private LenientAmortizationLedgerViews() {}

    public static LenientAmortizationLedgerView toLenientAmortizationLedgerView(LenientAmortizationLedger item) {
        return new LenientAmortizationLedgerView(
                item.getCode(),
                item.getLabel(),
                item.getTimezone(),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getExternalRef(),
                item.getSummary(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getDurationMinutes()),
                item.getDescription(),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientAmortizationLedgerView> toLenientAmortizationLedgerViews(List<LenientAmortizationLedger> items) {
        List<LenientAmortizationLedgerView> views = new ArrayList<>();
        for (LenientAmortizationLedger item : items) {
            views.add(toLenientAmortizationLedgerView(item));
        }
        return views;
    }

    public static double sumLenientAmortizationLedgerView(LenientAmortizationLedgerView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedMargin = Double.parseDouble(view.margin());
        return (double) parsedBatchSize + parsedExposure + parsedMargin;
    }
}
