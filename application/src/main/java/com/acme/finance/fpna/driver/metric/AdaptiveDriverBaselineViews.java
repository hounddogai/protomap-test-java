package com.acme.finance.fpna.driver.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveDriverBaselineViews {
    private AdaptiveDriverBaselineViews() {}

    public static AdaptiveDriverBaselineView toAdaptiveDriverBaselineView(AdaptiveDriverBaseline item) {
        return new AdaptiveDriverBaselineView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Text.truncate(item.getUnit(), 40),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.isApproved()),
                item.getCategory(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveDriverBaselineView> toAdaptiveDriverBaselineViews(List<AdaptiveDriverBaseline> items) {
        List<AdaptiveDriverBaselineView> views = new ArrayList<>();
        for (AdaptiveDriverBaseline item : items) {
            views.add(toAdaptiveDriverBaselineView(item));
        }
        return views;
    }

    public static double sumAdaptiveDriverBaselineView(AdaptiveDriverBaselineView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return parsedPrincipal + (double) parsedCapacity + parsedFloorValue;
    }
}
