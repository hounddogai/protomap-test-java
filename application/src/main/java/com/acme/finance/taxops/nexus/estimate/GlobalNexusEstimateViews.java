package com.acme.finance.taxops.nexus.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalNexusEstimateViews {
    private GlobalNexusEstimateViews() {}

    public static GlobalNexusEstimateView toGlobalNexusEstimateView(GlobalNexusEstimate item) {
        return new GlobalNexusEstimateView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getEndsAt()),
                item.getName(),
                Text.truncate(item.getRegion(), 120),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getOwnerId(), 64),
                String.valueOf(item.isPinned()),
                item.getLedgerCode(),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalNexusEstimateView> toGlobalNexusEstimateViews(List<GlobalNexusEstimate> items) {
        List<GlobalNexusEstimateView> views = new ArrayList<>();
        for (GlobalNexusEstimate item : items) {
            views.add(toGlobalNexusEstimateView(item));
        }
        return views;
    }

    public static double sumGlobalNexusEstimateView(GlobalNexusEstimateView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        int parsedPriority = Integer.parseInt(view.priority());
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        return (double) parsedEndsAt + (double) parsedPriority + parsedCeiling;
    }
}
