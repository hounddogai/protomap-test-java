package com.acme.finance.closeops.elimination.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class EliminationMilestoneViews {
    private EliminationMilestoneViews() {}

    public static EliminationMilestoneView toEliminationMilestoneView(EliminationMilestone item) {
        return new EliminationMilestoneView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.isApproved()),
                Text.truncate(item.getCostCenter(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<EliminationMilestoneView> toEliminationMilestoneViews(List<EliminationMilestone> items) {
        List<EliminationMilestoneView> views = new ArrayList<>();
        for (EliminationMilestone item : items) {
            views.add(toEliminationMilestoneView(item));
        }
        return views;
    }

    public static double sumEliminationMilestoneView(EliminationMilestoneView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedBudget = Double.parseDouble(view.budget());
        return (double) parsedValueDate + parsedPrincipal + parsedBudget;
    }
}
