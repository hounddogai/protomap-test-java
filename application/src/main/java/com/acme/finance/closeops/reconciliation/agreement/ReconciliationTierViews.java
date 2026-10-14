package com.acme.finance.closeops.reconciliation.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReconciliationTierViews {
    private ReconciliationTierViews() {}

    public static ReconciliationTierView toReconciliationTierView(ReconciliationTier item) {
        return new ReconciliationTierView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReconciliationTierView> toReconciliationTierViews(List<ReconciliationTier> items) {
        List<ReconciliationTierView> views = new ArrayList<>();
        for (ReconciliationTier item : items) {
            views.add(toReconciliationTierView(item));
        }
        return views;
    }

    public static double sumReconciliationTierView(ReconciliationTierView view) {
        double parsedMaximum = Double.parseDouble(view.maximum());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedRevision = Integer.parseInt(view.revision());
        return parsedMaximum + parsedFxRate + (double) parsedRevision;
    }
}
