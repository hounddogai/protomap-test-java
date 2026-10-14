package com.acme.finance.investor.distribution.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualDistributionAllocationViews {
    private ManualDistributionAllocationViews() {}

    public static ManualDistributionAllocationView toManualDistributionAllocationView(ManualDistributionAllocation item) {
        return new ManualDistributionAllocationView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                String.valueOf(item.isArchived()),
                Text.truncate(item.getTimezone(), 120),
                String.valueOf(item.isActive()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualDistributionAllocationView> toManualDistributionAllocationViews(List<ManualDistributionAllocation> items) {
        List<ManualDistributionAllocationView> views = new ArrayList<>();
        for (ManualDistributionAllocation item : items) {
            views.add(toManualDistributionAllocationView(item));
        }
        return views;
    }

    public static double sumManualDistributionAllocationView(ManualDistributionAllocationView view) {
        int parsedCapacity = Integer.parseInt(view.capacityText());
        return (double) parsedCapacity;
    }
}
