package com.acme.finance.taxops.nexus.budget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalNexusDigestViews {
    private GlobalNexusDigestViews() {}

    public static GlobalNexusDigestView toGlobalNexusDigestView(GlobalNexusDigest item) {
        return new GlobalNexusDigestView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getFiscalPeriod(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalNexusDigestView> toGlobalNexusDigestViews(List<GlobalNexusDigest> items) {
        List<GlobalNexusDigestView> views = new ArrayList<>();
        for (GlobalNexusDigest item : items) {
            views.add(toGlobalNexusDigestView(item));
        }
        return views;
    }

    public static double sumGlobalNexusDigestView(GlobalNexusDigestView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        double parsedWeight = Double.parseDouble(view.weightText());
        return (double) parsedPriority + parsedWeight;
    }
}
