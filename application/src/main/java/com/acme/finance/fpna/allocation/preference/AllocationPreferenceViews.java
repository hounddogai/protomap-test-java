package com.acme.finance.fpna.allocation.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationPreferenceViews {
    private AllocationPreferenceViews() {}

    public static AllocationPreferenceView toAllocationPreferenceView(AllocationPreference item) {
        return new AllocationPreferenceView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 80),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getName(),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getPriority()),
                Text.truncate(item.getChannel(), 120),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationPreferenceView> toAllocationPreferenceViews(List<AllocationPreference> items) {
        List<AllocationPreferenceView> views = new ArrayList<>();
        for (AllocationPreference item : items) {
            views.add(toAllocationPreferenceView(item));
        }
        return views;
    }

    public static double sumAllocationPreferenceView(AllocationPreferenceView view) {
        double parsedCost = Double.parseDouble(view.costText());
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedVersion = Integer.parseInt(view.version());
        return parsedCost + parsedRatio + (double) parsedVersion;
    }
}
