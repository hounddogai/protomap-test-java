package com.acme.finance.spendctl.spendlimit.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SpendLimitSlotViews {
    private SpendLimitSlotViews() {}

    public static SpendLimitSlotView toSpendLimitSlotView(SpendLimitSlot item) {
        return new SpendLimitSlotView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                Integer.toString(item.getCreatedAt()),
                item.getChannel(),
                String.valueOf(item.isApproved()),
                Text.truncate(item.getSegment(), 64),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SpendLimitSlotView> toSpendLimitSlotViews(List<SpendLimitSlot> items) {
        List<SpendLimitSlotView> views = new ArrayList<>();
        for (SpendLimitSlot item : items) {
            views.add(toSpendLimitSlotView(item));
        }
        return views;
    }

    public static double sumSpendLimitSlotView(SpendLimitSlotView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedBudget = Double.parseDouble(view.budgetText());
        return (double) parsedCreatedAt + (double) parsedRetries + parsedBudget;
    }
}
