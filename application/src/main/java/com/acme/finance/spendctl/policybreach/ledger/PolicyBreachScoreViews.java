package com.acme.finance.spendctl.policybreach.ledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PolicyBreachScoreViews {
    private PolicyBreachScoreViews() {}

    public static PolicyBreachScoreView toPolicyBreachScoreView(PolicyBreachScore item) {
        return new PolicyBreachScoreView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getDurationMinutes()),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getEntityCode(),
                Text.truncate(item.getCountry(), 120),
                item.getInvoiceRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PolicyBreachScoreView> toPolicyBreachScoreViews(List<PolicyBreachScore> items) {
        List<PolicyBreachScoreView> views = new ArrayList<>();
        for (PolicyBreachScore item : items) {
            views.add(toPolicyBreachScoreView(item));
        }
        return views;
    }

    public static double sumPolicyBreachScoreView(PolicyBreachScoreView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedWindowDays + parsedMargin + (double) parsedDurationMinutes;
    }
}
