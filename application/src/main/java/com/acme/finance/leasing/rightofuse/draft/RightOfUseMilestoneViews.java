package com.acme.finance.leasing.rightofuse.draft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUseMilestoneViews {
    private RightOfUseMilestoneViews() {}

    public static RightOfUseMilestoneView toRightOfUseMilestoneView(RightOfUseMilestone item) {
        return new RightOfUseMilestoneView(
                item.getCode(),
                item.getTitle(),
                String.valueOf(item.isActive()),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getGraceDays()),
                item.getInvoiceRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RightOfUseMilestoneView> toRightOfUseMilestoneViews(List<RightOfUseMilestone> items) {
        List<RightOfUseMilestoneView> views = new ArrayList<>();
        for (RightOfUseMilestone item : items) {
            views.add(toRightOfUseMilestoneView(item));
        }
        return views;
    }

    public static double sumRightOfUseMilestoneView(RightOfUseMilestoneView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return parsedMargin + (double) parsedGraceDays;
    }
}
