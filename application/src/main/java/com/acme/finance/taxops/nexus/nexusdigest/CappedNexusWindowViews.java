package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedNexusWindowViews {
    private CappedNexusWindowViews() {}

    public static CappedNexusWindowView toCappedNexusWindowView(CappedNexusWindow item) {
        return new CappedNexusWindowView(
                item.getCode(),
                item.getName(),
                item.getRegion(),
                Integer.toString(item.getPriority()),
                item.getPhone(),
                item.getExternalRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedNexusWindowView> toCappedNexusWindowViews(List<CappedNexusWindow> items) {
        List<CappedNexusWindowView> views = new ArrayList<>();
        for (CappedNexusWindow item : items) {
            views.add(toCappedNexusWindowView(item));
        }
        return views;
    }

    public static double sumCappedNexusWindowView(CappedNexusWindowView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        return (double) parsedPriority;
    }
}
