package com.acme.finance.leasing.amortization.template;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledAmortizationAssignmentViews {
    private ScheduledAmortizationAssignmentViews() {}

    public static ScheduledAmortizationAssignmentView toScheduledAmortizationAssignmentView(ScheduledAmortizationAssignment item) {
        return new ScheduledAmortizationAssignmentView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getLocale(),
                item.getName(),
                item.getReviewer(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledAmortizationAssignmentView> toScheduledAmortizationAssignmentViews(List<ScheduledAmortizationAssignment> items) {
        List<ScheduledAmortizationAssignmentView> views = new ArrayList<>();
        for (ScheduledAmortizationAssignment item : items) {
            views.add(toScheduledAmortizationAssignmentView(item));
        }
        return views;
    }

    public static double sumScheduledAmortizationAssignmentView(ScheduledAmortizationAssignmentView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return (double) parsedPriority + (double) parsedGraceDays + (double) parsedBatchSize;
    }
}
