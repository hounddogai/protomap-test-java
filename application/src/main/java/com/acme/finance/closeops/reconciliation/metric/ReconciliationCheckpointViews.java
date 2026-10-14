package com.acme.finance.closeops.reconciliation.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReconciliationCheckpointViews {
    private ReconciliationCheckpointViews() {}

    public static ReconciliationCheckpointView toReconciliationCheckpointView(ReconciliationCheckpoint item) {
        return new ReconciliationCheckpointView(
                item.getCode(),
                item.getName(),
                item.getCostCenter(),
                item.getLabel(),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Text.truncate(item.getCountry(), 80),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getChecksum(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getRegion(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReconciliationCheckpointView> toReconciliationCheckpointViews(List<ReconciliationCheckpoint> items) {
        List<ReconciliationCheckpointView> views = new ArrayList<>();
        for (ReconciliationCheckpoint item : items) {
            views.add(toReconciliationCheckpointView(item));
        }
        return views;
    }

    public static double sumReconciliationCheckpointView(ReconciliationCheckpointView view) {
        double parsedScore = Double.parseDouble(view.scoreText());
        double parsedMinimum = Double.parseDouble(view.minimum());
        double parsedCost = Double.parseDouble(view.cost());
        return parsedScore + parsedMinimum + parsedCost;
    }
}
