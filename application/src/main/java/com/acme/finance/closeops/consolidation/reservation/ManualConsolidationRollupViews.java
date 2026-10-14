package com.acme.finance.closeops.consolidation.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualConsolidationRollupViews {
    private ManualConsolidationRollupViews() {}

    public static ManualConsolidationRollupView toManualConsolidationRollupView(ManualConsolidationRollup item) {
        return new ManualConsolidationRollupView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getStartsAt()),
                item.getCategory(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualConsolidationRollupView> toManualConsolidationRollupViews(List<ManualConsolidationRollup> items) {
        List<ManualConsolidationRollupView> views = new ArrayList<>();
        for (ManualConsolidationRollup item : items) {
            views.add(toManualConsolidationRollupView(item));
        }
        return views;
    }

    public static double sumManualConsolidationRollupView(ManualConsolidationRollupView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return (double) parsedStartsAt;
    }
}
