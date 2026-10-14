package com.acme.finance.closeops.periodclose.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledPeriodCloseAllocationViews {
    private ScheduledPeriodCloseAllocationViews() {}

    public static ScheduledPeriodCloseAllocationView toScheduledPeriodCloseAllocationView(ScheduledPeriodCloseAllocation item) {
        return new ScheduledPeriodCloseAllocationView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getLabel(), 120),
                item.getLedgerCode(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledPeriodCloseAllocationView> toScheduledPeriodCloseAllocationViews(List<ScheduledPeriodCloseAllocation> items) {
        List<ScheduledPeriodCloseAllocationView> views = new ArrayList<>();
        for (ScheduledPeriodCloseAllocation item : items) {
            views.add(toScheduledPeriodCloseAllocationView(item));
        }
        return views;
    }

    public static double sumScheduledPeriodCloseAllocationView(ScheduledPeriodCloseAllocationView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return parsedFxRate + parsedFloorValue;
    }
}
