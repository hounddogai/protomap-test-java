package com.acme.finance.taxops.nexus.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NexusBaselineViews {
    private NexusBaselineViews() {}

    public static NexusBaselineView toNexusBaselineView(NexusBaseline item) {
        return new NexusBaselineView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                item.getContactEmail(),
                Text.truncate(item.getChannel(), 120),
                Text.truncate(item.getLabel(), 80),
                item.getSegment(),
                Integer.toString(item.getPriority()),
                item.getReviewer(),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NexusBaselineView> toNexusBaselineViews(List<NexusBaseline> items) {
        List<NexusBaselineView> views = new ArrayList<>();
        for (NexusBaseline item : items) {
            views.add(toNexusBaselineView(item));
        }
        return views;
    }

    public static double sumNexusBaselineView(NexusBaselineView view) {
        int parsedPriority = Integer.parseInt(view.priorityText());
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedMaximum = Double.parseDouble(view.maximumText());
        return (double) parsedPriority + (double) parsedRevision + parsedMaximum;
    }
}
