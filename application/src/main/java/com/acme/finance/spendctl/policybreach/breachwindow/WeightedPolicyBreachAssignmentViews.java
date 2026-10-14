package com.acme.finance.spendctl.policybreach.breachwindow;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedPolicyBreachAssignmentViews {
    private WeightedPolicyBreachAssignmentViews() {}

    public static WeightedPolicyBreachAssignmentView toWeightedPolicyBreachAssignmentView(WeightedPolicyBreachAssignment item) {
        return new WeightedPolicyBreachAssignmentView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                Integer.toString(item.getBookingDate()),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedPolicyBreachAssignmentView> toWeightedPolicyBreachAssignmentViews(List<WeightedPolicyBreachAssignment> items) {
        List<WeightedPolicyBreachAssignmentView> views = new ArrayList<>();
        for (WeightedPolicyBreachAssignment item : items) {
            views.add(toWeightedPolicyBreachAssignmentView(item));
        }
        return views;
    }

    public static double sumWeightedPolicyBreachAssignmentView(WeightedPolicyBreachAssignmentView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return (double) parsedBookingDate + parsedFxRate;
    }
}
