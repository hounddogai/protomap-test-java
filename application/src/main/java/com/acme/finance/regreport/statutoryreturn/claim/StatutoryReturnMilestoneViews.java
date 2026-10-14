package com.acme.finance.regreport.statutoryreturn.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnMilestoneViews {
    private StatutoryReturnMilestoneViews() {}

    public static StatutoryReturnMilestoneView toStatutoryReturnMilestoneView(StatutoryReturnMilestone item) {
        return new StatutoryReturnMilestoneView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.isApproved()),
                item.getLedgerCode(),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StatutoryReturnMilestoneView> toStatutoryReturnMilestoneViews(List<StatutoryReturnMilestone> items) {
        List<StatutoryReturnMilestoneView> views = new ArrayList<>();
        for (StatutoryReturnMilestone item : items) {
            views.add(toStatutoryReturnMilestoneView(item));
        }
        return views;
    }

    public static double sumStatutoryReturnMilestoneView(StatutoryReturnMilestoneView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return parsedPrincipal + (double) parsedBatchSize + (double) parsedExpiresAt;
    }
}
