package com.acme.finance.leasing.amortization.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalAmortizationOverrideViews {
    private GlobalAmortizationOverrideViews() {}

    public static GlobalAmortizationOverrideView toGlobalAmortizationOverrideView(GlobalAmortizationOverride item) {
        return new GlobalAmortizationOverrideView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalAmortizationOverrideView> toGlobalAmortizationOverrideViews(List<GlobalAmortizationOverride> items) {
        List<GlobalAmortizationOverrideView> views = new ArrayList<>();
        for (GlobalAmortizationOverride item : items) {
            views.add(toGlobalAmortizationOverrideView(item));
        }
        return views;
    }

    public static double sumGlobalAmortizationOverrideView(GlobalAmortizationOverrideView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        double parsedWeight = Double.parseDouble(view.weightText());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return parsedTaxRate + parsedWeight + (double) parsedGraceDays;
    }
}
