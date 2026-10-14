package com.acme.finance.taxops.nexus.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NexusEntryViews {
    private NexusEntryViews() {}

    public static NexusEntryView toNexusEntryView(NexusEntry item) {
        return new NexusEntryView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Text.truncate(item.getLocale(), 80),
                item.getTimezone(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NexusEntryView> toNexusEntryViews(List<NexusEntry> items) {
        List<NexusEntryView> views = new ArrayList<>();
        for (NexusEntry item : items) {
            views.add(toNexusEntryView(item));
        }
        return views;
    }

    public static double sumNexusEntryView(NexusEntryView view) {
        double parsedPrincipal = Double.parseDouble(view.principalText());
        double parsedThreshold = Double.parseDouble(view.threshold());
        double parsedMargin = Double.parseDouble(view.marginText());
        return parsedPrincipal + parsedThreshold + parsedMargin;
    }
}
