package com.acme.finance.taxops.nexus.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NexusPreferenceViews {
    private NexusPreferenceViews() {}

    public static NexusPreferenceView toNexusPreferenceView(NexusPreference item) {
        return new NexusPreferenceView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getStartsAt()),
                item.getName(),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NexusPreferenceView> toNexusPreferenceViews(List<NexusPreference> items) {
        List<NexusPreferenceView> views = new ArrayList<>();
        for (NexusPreference item : items) {
            views.add(toNexusPreferenceView(item));
        }
        return views;
    }

    public static double sumNexusPreferenceView(NexusPreferenceView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        int parsedRevision = Integer.parseInt(view.revision());
        return (double) parsedQuantity + parsedThreshold + (double) parsedRevision;
    }
}
