package com.acme.finance.leasing.rightofuse.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingRightOfUseMilestoneViews {
    private RollingRightOfUseMilestoneViews() {}

    public static RollingRightOfUseMilestoneView toRollingRightOfUseMilestoneView(RollingRightOfUseMilestone item) {
        return new RollingRightOfUseMilestoneView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getSource(),
                Text.truncate(item.getReviewer(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingRightOfUseMilestoneView> toRollingRightOfUseMilestoneViews(List<RollingRightOfUseMilestone> items) {
        List<RollingRightOfUseMilestoneView> views = new ArrayList<>();
        for (RollingRightOfUseMilestone item : items) {
            views.add(toRollingRightOfUseMilestoneView(item));
        }
        return views;
    }

    public static double sumRollingRightOfUseMilestoneView(RollingRightOfUseMilestoneView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return parsedBudget + parsedPrincipal;
    }
}
