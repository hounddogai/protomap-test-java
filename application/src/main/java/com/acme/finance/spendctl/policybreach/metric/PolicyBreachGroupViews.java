package com.acme.finance.spendctl.policybreach.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PolicyBreachGroupViews {
    private PolicyBreachGroupViews() {}

    public static PolicyBreachGroupView toPolicyBreachGroupView(PolicyBreachGroup item) {
        return new PolicyBreachGroupView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getTitle(), 64),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Text.truncate(item.getSource(), 40),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getSummary(),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getExpiresAt()),
                item.getLabel(),
                item.getRegion(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PolicyBreachGroupView> toPolicyBreachGroupViews(List<PolicyBreachGroup> items) {
        List<PolicyBreachGroupView> views = new ArrayList<>();
        for (PolicyBreachGroup item : items) {
            views.add(toPolicyBreachGroupView(item));
        }
        return views;
    }

    public static double sumPolicyBreachGroupView(PolicyBreachGroupView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return parsedInterestRate + parsedExposure + (double) parsedBookingDate;
    }
}
