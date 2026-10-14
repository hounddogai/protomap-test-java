package com.acme.finance.cashmgmt.sweep.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredSweepCycleViews {
    private TieredSweepCycleViews() {}

    public static TieredSweepCycleView toTieredSweepCycleView(TieredSweepCycle item) {
        return new TieredSweepCycleView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                Integer.toString(item.getRevision()),
                item.getContactEmail(),
                Integer.toString(item.getRetries()),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredSweepCycleView> toTieredSweepCycleViews(List<TieredSweepCycle> items) {
        List<TieredSweepCycleView> views = new ArrayList<>();
        for (TieredSweepCycle item : items) {
            views.add(toTieredSweepCycleView(item));
        }
        return views;
    }

    public static double sumTieredSweepCycleView(TieredSweepCycleView view) {
        int parsedRevision = Integer.parseInt(view.revisionText());
        int parsedRetries = Integer.parseInt(view.retriesText());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedRevision + (double) parsedRetries + parsedTaxRate;
    }
}
