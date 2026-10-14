package com.acme.finance.regreport.attestation.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictAttestationBaselineViews {
    private StrictAttestationBaselineViews() {}

    public static StrictAttestationBaselineView toStrictAttestationBaselineView(StrictAttestationBaseline item) {
        return new StrictAttestationBaselineView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Text.truncate(item.getUnit(), 120),
                Text.truncate(item.getName(), 120),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictAttestationBaselineView> toStrictAttestationBaselineViews(List<StrictAttestationBaseline> items) {
        List<StrictAttestationBaselineView> views = new ArrayList<>();
        for (StrictAttestationBaseline item : items) {
            views.add(toStrictAttestationBaselineView(item));
        }
        return views;
    }

    public static double sumStrictAttestationBaselineView(StrictAttestationBaselineView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedRetries = Integer.parseInt(view.retries());
        return parsedWeight + parsedCeiling + (double) parsedRetries;
    }
}
