package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackReconciliationDraftViews {
    private FallbackReconciliationDraftViews() {}

    public static FallbackReconciliationDraftView toFallbackReconciliationDraftView(FallbackReconciliationDraft item) {
        return new FallbackReconciliationDraftView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                Integer.toString(item.getWindowDays()),
                Text.truncate(item.getCountry(), 40),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackReconciliationDraftView> toFallbackReconciliationDraftViews(List<FallbackReconciliationDraft> items) {
        List<FallbackReconciliationDraftView> views = new ArrayList<>();
        for (FallbackReconciliationDraft item : items) {
            views.add(toFallbackReconciliationDraftView(item));
        }
        return views;
    }

    public static double sumFallbackReconciliationDraftView(FallbackReconciliationDraftView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDaysText());
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        return (double) parsedWindowDays + parsedExposure + parsedInterestRate;
    }
}
