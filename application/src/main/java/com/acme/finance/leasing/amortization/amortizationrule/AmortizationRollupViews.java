package com.acme.finance.leasing.amortization.amortizationrule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AmortizationRollupViews {
    private AmortizationRollupViews() {}

    public static AmortizationRollupView toAmortizationRollupView(AmortizationRollup item) {
        return new AmortizationRollupView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AmortizationRollupView> toAmortizationRollupViews(List<AmortizationRollup> items) {
        List<AmortizationRollupView> views = new ArrayList<>();
        for (AmortizationRollup item : items) {
            views.add(toAmortizationRollupView(item));
        }
        return views;
    }

    public static double sumAmortizationRollupView(AmortizationRollupView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedRate = Double.parseDouble(view.rate());
        int parsedVersion = Integer.parseInt(view.versionText());
        return (double) parsedAttempts + parsedRate + (double) parsedVersion;
    }
}
