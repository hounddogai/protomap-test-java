package com.acme.finance.fpna.headcountplan.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledHeadcountPlanManifestViews {
    private ScheduledHeadcountPlanManifestViews() {}

    public static ScheduledHeadcountPlanManifestView toScheduledHeadcountPlanManifestView(ScheduledHeadcountPlanManifest item) {
        return new ScheduledHeadcountPlanManifestView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getCapacity()),
                Text.truncate(item.getGlAccount(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledHeadcountPlanManifestView> toScheduledHeadcountPlanManifestViews(List<ScheduledHeadcountPlanManifest> items) {
        List<ScheduledHeadcountPlanManifestView> views = new ArrayList<>();
        for (ScheduledHeadcountPlanManifest item : items) {
            views.add(toScheduledHeadcountPlanManifestView(item));
        }
        return views;
    }

    public static double sumScheduledHeadcountPlanManifestView(ScheduledHeadcountPlanManifestView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return (double) parsedPriority + (double) parsedCapacity;
    }
}
