package com.acme.finance.investor.allocation.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictAllocationRuleViews {
    private StrictAllocationRuleViews() {}

    public static StrictAllocationRuleView toStrictAllocationRuleView(StrictAllocationRule item) {
        return new StrictAllocationRuleView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getName(), 40),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getCostCenter(),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.isArchived()),
                Text.truncate(item.getCurrency(), 120),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictAllocationRuleView> toStrictAllocationRuleViews(List<StrictAllocationRule> items) {
        List<StrictAllocationRuleView> views = new ArrayList<>();
        for (StrictAllocationRule item : items) {
            views.add(toStrictAllocationRuleView(item));
        }
        return views;
    }

    public static double sumStrictAllocationRuleView(StrictAllocationRuleView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedLimit = Integer.parseInt(view.limit());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return parsedInterestRate + (double) parsedLimit + (double) parsedDurationMinutes;
    }
}
