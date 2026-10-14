package com.acme.finance.closeops.accrual.estimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AccrualRuleViews {
    private AccrualRuleViews() {}

    public static AccrualRuleView toAccrualRuleView(AccrualRule item) {
        return new AccrualRuleView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getDurationMinutes()),
                item.getLedgerCode(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AccrualRuleView> toAccrualRuleViews(List<AccrualRule> items) {
        List<AccrualRuleView> views = new ArrayList<>();
        for (AccrualRule item : items) {
            views.add(toAccrualRuleView(item));
        }
        return views;
    }

    public static double sumAccrualRuleView(AccrualRuleView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        double parsedRate = Double.parseDouble(view.rate());
        return (double) parsedDurationMinutes + parsedRate;
    }
}
