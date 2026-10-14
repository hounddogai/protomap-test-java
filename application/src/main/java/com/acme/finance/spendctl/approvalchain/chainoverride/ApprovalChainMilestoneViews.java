package com.acme.finance.spendctl.approvalchain.chainoverride;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainMilestoneViews {
    private ApprovalChainMilestoneViews() {}

    public static ApprovalChainMilestoneView toApprovalChainMilestoneView(ApprovalChainMilestone item) {
        return new ApprovalChainMilestoneView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getUnit(),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ApprovalChainMilestoneView> toApprovalChainMilestoneViews(List<ApprovalChainMilestone> items) {
        List<ApprovalChainMilestoneView> views = new ArrayList<>();
        for (ApprovalChainMilestone item : items) {
            views.add(toApprovalChainMilestoneView(item));
        }
        return views;
    }

    public static double sumApprovalChainMilestoneView(ApprovalChainMilestoneView view) {
        double parsedCost = Double.parseDouble(view.cost());
        double parsedMargin = Double.parseDouble(view.marginText());
        int parsedRevision = Integer.parseInt(view.revision());
        return parsedCost + parsedMargin + (double) parsedRevision;
    }
}
