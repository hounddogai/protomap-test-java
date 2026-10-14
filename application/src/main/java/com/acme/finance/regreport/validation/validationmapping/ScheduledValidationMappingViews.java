package com.acme.finance.regreport.validation.validationmapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledValidationMappingViews {
    private ScheduledValidationMappingViews() {}

    public static ScheduledValidationMappingView toScheduledValidationMappingView(ScheduledValidationMapping item) {
        return new ScheduledValidationMappingView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledValidationMappingView> toScheduledValidationMappingViews(List<ScheduledValidationMapping> items) {
        List<ScheduledValidationMappingView> views = new ArrayList<>();
        for (ScheduledValidationMapping item : items) {
            views.add(toScheduledValidationMappingView(item));
        }
        return views;
    }

    public static double sumScheduledValidationMappingView(ScheduledValidationMappingView view) {
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return (double) parsedValueDate + (double) parsedGraceDays + parsedApprovalLimit;
    }
}
