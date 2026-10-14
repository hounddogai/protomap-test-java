package com.acme.finance.regreport.validation.validationtemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingValidationPolicyViews {
    private RollingValidationPolicyViews() {}

    public static RollingValidationPolicyView toRollingValidationPolicyView(RollingValidationPolicy item) {
        return new RollingValidationPolicyView(
                item.getCode(),
                item.getLabel(),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getReviewer(),
                Integer.toString(item.getStartsAt()),
                item.getGlAccount(),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingValidationPolicyView> toRollingValidationPolicyViews(List<RollingValidationPolicy> items) {
        List<RollingValidationPolicyView> views = new ArrayList<>();
        for (RollingValidationPolicy item : items) {
            views.add(toRollingValidationPolicyView(item));
        }
        return views;
    }

    public static double sumRollingValidationPolicyView(RollingValidationPolicyView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return parsedTaxRate + (double) parsedStartsAt + (double) parsedBookingDate;
    }
}
