package com.acme.finance.spendctl.spendlimit.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedSpendLimitMilestoneViews {
    private CappedSpendLimitMilestoneViews() {}

    public static CappedSpendLimitMilestoneView toCappedSpendLimitMilestoneView(CappedSpendLimitMilestone item) {
        return new CappedSpendLimitMilestoneView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getCapacity()),
                Text.truncate(item.getCategory(), 80),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Text.truncate(item.getTitle(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedSpendLimitMilestoneView> toCappedSpendLimitMilestoneViews(List<CappedSpendLimitMilestone> items) {
        List<CappedSpendLimitMilestoneView> views = new ArrayList<>();
        for (CappedSpendLimitMilestone item : items) {
            views.add(toCappedSpendLimitMilestoneView(item));
        }
        return views;
    }

    public static double sumCappedSpendLimitMilestoneView(CappedSpendLimitMilestoneView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        double parsedAmount = Double.parseDouble(view.amount());
        return (double) parsedCapacity + (double) parsedGraceDays + parsedAmount;
    }
}
