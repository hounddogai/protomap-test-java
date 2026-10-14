package com.acme.finance.investor.distribution.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DistributionThresholdViews {
    private DistributionThresholdViews() {}

    public static DistributionThresholdView toDistributionThresholdView(DistributionThreshold item) {
        return new DistributionThresholdView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getUpdatedAt()),
                item.getEntityCode(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getCurrency(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Text.truncate(item.getName(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DistributionThresholdView> toDistributionThresholdViews(List<DistributionThreshold> items) {
        List<DistributionThresholdView> views = new ArrayList<>();
        for (DistributionThreshold item : items) {
            views.add(toDistributionThresholdView(item));
        }
        return views;
    }

    public static double sumDistributionThresholdView(DistributionThresholdView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        double parsedWeight = Double.parseDouble(view.weight());
        return parsedFloorValue + (double) parsedUpdatedAt + parsedWeight;
    }
}
