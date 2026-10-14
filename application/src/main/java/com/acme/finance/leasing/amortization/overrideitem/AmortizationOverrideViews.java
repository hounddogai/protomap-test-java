package com.acme.finance.leasing.amortization.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AmortizationOverrideViews {
    private AmortizationOverrideViews() {}

    public static AmortizationOverrideView toAmortizationOverrideView(AmortizationOverride item) {
        return new AmortizationOverrideView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                item.getSource(),
                Integer.toString(item.getEndsAt()),
                item.getSegment(),
                item.getSummary(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AmortizationOverrideView> toAmortizationOverrideViews(List<AmortizationOverride> items) {
        List<AmortizationOverrideView> views = new ArrayList<>();
        for (AmortizationOverride item : items) {
            views.add(toAmortizationOverrideView(item));
        }
        return views;
    }

    public static double sumAmortizationOverrideView(AmortizationOverrideView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedAmount = Double.parseDouble(view.amountText());
        double parsedExposure = Double.parseDouble(view.exposure());
        return (double) parsedEndsAt + parsedAmount + parsedExposure;
    }
}
