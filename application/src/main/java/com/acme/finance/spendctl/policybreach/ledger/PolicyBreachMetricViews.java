package com.acme.finance.spendctl.policybreach.ledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PolicyBreachMetricViews {
    private PolicyBreachMetricViews() {}

    public static PolicyBreachMetricView toPolicyBreachMetricView(PolicyBreachMetric item) {
        return new PolicyBreachMetricView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                item.getEntityCode(),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getContactEmail(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PolicyBreachMetricView> toPolicyBreachMetricViews(List<PolicyBreachMetric> items) {
        List<PolicyBreachMetricView> views = new ArrayList<>();
        for (PolicyBreachMetric item : items) {
            views.add(toPolicyBreachMetricView(item));
        }
        return views;
    }

    public static double sumPolicyBreachMetricView(PolicyBreachMetricView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        double parsedRatio = Double.parseDouble(view.ratioText());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return (double) parsedBookingDate + parsedRatio + parsedCeiling;
    }
}
