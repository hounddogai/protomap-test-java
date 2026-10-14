package com.acme.finance.fpna.allocation.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationThresholdViews {
    private AllocationThresholdViews() {}

    public static AllocationThresholdView toAllocationThresholdView(AllocationThreshold item) {
        return new AllocationThresholdView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getLocale(),
                item.getCurrency(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationThresholdView> toAllocationThresholdViews(List<AllocationThreshold> items) {
        List<AllocationThresholdView> views = new ArrayList<>();
        for (AllocationThreshold item : items) {
            views.add(toAllocationThresholdView(item));
        }
        return views;
    }

    public static double sumAllocationThresholdView(AllocationThresholdView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return parsedCeiling;
    }
}
