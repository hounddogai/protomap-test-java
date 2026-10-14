package com.acme.finance.revrec.schedule.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyScheduleSnapshotViews {
    private LegacyScheduleSnapshotViews() {}

    public static LegacyScheduleSnapshotView toLegacyScheduleSnapshotView(LegacyScheduleSnapshot item) {
        return new LegacyScheduleSnapshotView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                Text.truncate(item.getNotes(), 80),
                Text.truncate(item.getSummary(), 80),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getChecksum(),
                Text.truncate(item.getCountry(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyScheduleSnapshotView> toLegacyScheduleSnapshotViews(List<LegacyScheduleSnapshot> items) {
        List<LegacyScheduleSnapshotView> views = new ArrayList<>();
        for (LegacyScheduleSnapshot item : items) {
            views.add(toLegacyScheduleSnapshotView(item));
        }
        return views;
    }

    public static double sumLegacyScheduleSnapshotView(LegacyScheduleSnapshotView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        double parsedCost = Double.parseDouble(view.cost());
        double parsedBudget = Double.parseDouble(view.budgetText());
        return parsedFloorValue + parsedCost + parsedBudget;
    }
}
