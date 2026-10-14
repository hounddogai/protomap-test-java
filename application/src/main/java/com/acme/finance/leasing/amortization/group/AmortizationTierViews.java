package com.acme.finance.leasing.amortization.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AmortizationTierViews {
    private AmortizationTierViews() {}

    public static AmortizationTierView toAmortizationTierView(AmortizationTier item) {
        return new AmortizationTierView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                item.getSegment(),
                item.getDescription(),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AmortizationTierView> toAmortizationTierViews(List<AmortizationTier> items) {
        List<AmortizationTierView> views = new ArrayList<>();
        for (AmortizationTier item : items) {
            views.add(toAmortizationTierView(item));
        }
        return views;
    }

    public static double sumAmortizationTierView(AmortizationTierView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedMargin = Double.parseDouble(view.margin());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return (double) parsedRetries + parsedMargin + parsedCeiling;
    }
}
