package com.acme.finance.leasing.remeasurement.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackRemeasurementRollupViews {
    private FallbackRemeasurementRollupViews() {}

    public static FallbackRemeasurementRollupView toFallbackRemeasurementRollupView(FallbackRemeasurementRollup item) {
        return new FallbackRemeasurementRollupView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackRemeasurementRollupView> toFallbackRemeasurementRollupViews(List<FallbackRemeasurementRollup> items) {
        List<FallbackRemeasurementRollupView> views = new ArrayList<>();
        for (FallbackRemeasurementRollup item : items) {
            views.add(toFallbackRemeasurementRollupView(item));
        }
        return views;
    }

    public static double sumFallbackRemeasurementRollupView(FallbackRemeasurementRollupView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return parsedExposure + (double) parsedValueDate + parsedTaxRate;
    }
}
