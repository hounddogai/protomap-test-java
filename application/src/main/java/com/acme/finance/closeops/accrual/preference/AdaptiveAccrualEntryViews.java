package com.acme.finance.closeops.accrual.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveAccrualEntryViews {
    private AdaptiveAccrualEntryViews() {}

    public static AdaptiveAccrualEntryView toAdaptiveAccrualEntryView(AdaptiveAccrualEntry item) {
        return new AdaptiveAccrualEntryView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                item.getDescription(),
                Text.truncate(item.getLedgerCode(), 64),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getGlAccount(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getPriority()),
                item.getSummary(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveAccrualEntryView> toAdaptiveAccrualEntryViews(List<AdaptiveAccrualEntry> items) {
        List<AdaptiveAccrualEntryView> views = new ArrayList<>();
        for (AdaptiveAccrualEntry item : items) {
            views.add(toAdaptiveAccrualEntryView(item));
        }
        return views;
    }

    public static double sumAdaptiveAccrualEntryView(AdaptiveAccrualEntryView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return (double) parsedTenorDays + parsedInterestRate + parsedMinimum;
    }
}
