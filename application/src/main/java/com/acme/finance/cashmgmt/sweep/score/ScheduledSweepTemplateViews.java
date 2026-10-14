package com.acme.finance.cashmgmt.sweep.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledSweepTemplateViews {
    private ScheduledSweepTemplateViews() {}

    public static ScheduledSweepTemplateView toScheduledSweepTemplateView(ScheduledSweepTemplate item) {
        return new ScheduledSweepTemplateView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getCapacity()),
                item.getRegion(),
                item.getOwnerId(),
                Text.truncate(item.getGlAccount(), 64),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledSweepTemplateView> toScheduledSweepTemplateViews(List<ScheduledSweepTemplate> items) {
        List<ScheduledSweepTemplateView> views = new ArrayList<>();
        for (ScheduledSweepTemplate item : items) {
            views.add(toScheduledSweepTemplateView(item));
        }
        return views;
    }

    public static double sumScheduledSweepTemplateView(ScheduledSweepTemplateView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return (double) parsedCapacity + parsedApprovalLimit;
    }
}
