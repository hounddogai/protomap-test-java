package com.acme.finance.leasing.remeasurement.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedRemeasurementLedgerViews {
    private WeightedRemeasurementLedgerViews() {}

    public static WeightedRemeasurementLedgerView toWeightedRemeasurementLedgerView(WeightedRemeasurementLedger item) {
        return new WeightedRemeasurementLedgerView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.isActive()),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedRemeasurementLedgerView> toWeightedRemeasurementLedgerViews(List<WeightedRemeasurementLedger> items) {
        List<WeightedRemeasurementLedgerView> views = new ArrayList<>();
        for (WeightedRemeasurementLedger item : items) {
            views.add(toWeightedRemeasurementLedgerView(item));
        }
        return views;
    }

    public static double sumWeightedRemeasurementLedgerView(WeightedRemeasurementLedgerView view) {
        double parsedMaximum = Double.parseDouble(view.maximum());
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        int parsedRevision = Integer.parseInt(view.revision());
        return parsedMaximum + (double) parsedCreatedAt + (double) parsedRevision;
    }
}
