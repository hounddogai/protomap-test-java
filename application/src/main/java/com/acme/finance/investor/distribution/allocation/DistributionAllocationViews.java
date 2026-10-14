package com.acme.finance.investor.distribution.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DistributionAllocationViews {
    private DistributionAllocationViews() {}

    public static DistributionAllocationView toDistributionAllocationView(DistributionAllocation item) {
        return new DistributionAllocationView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getTitle(), 40),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getDescription(),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DistributionAllocationView> toDistributionAllocationViews(List<DistributionAllocation> items) {
        List<DistributionAllocationView> views = new ArrayList<>();
        for (DistributionAllocation item : items) {
            views.add(toDistributionAllocationView(item));
        }
        return views;
    }

    public static double sumDistributionAllocationView(DistributionAllocationView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return parsedThreshold + (double) parsedStartsAt;
    }
}
