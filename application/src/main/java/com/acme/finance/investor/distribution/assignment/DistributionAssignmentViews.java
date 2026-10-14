package com.acme.finance.investor.distribution.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DistributionAssignmentViews {
    private DistributionAssignmentViews() {}

    public static DistributionAssignmentView toDistributionAssignmentView(DistributionAssignment item) {
        return new DistributionAssignmentView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                item.getSummary(),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getGraceDays()),
                Text.truncate(item.getInvoiceRef(), 120),
                item.getReviewer(),
                String.valueOf(item.isActive()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DistributionAssignmentView> toDistributionAssignmentViews(List<DistributionAssignment> items) {
        List<DistributionAssignmentView> views = new ArrayList<>();
        for (DistributionAssignment item : items) {
            views.add(toDistributionAssignmentView(item));
        }
        return views;
    }

    public static double sumDistributionAssignmentView(DistributionAssignmentView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedMaximum = Double.parseDouble(view.maximum());
        double parsedRate = Double.parseDouble(view.rate());
        return (double) parsedAttempts + parsedMaximum + parsedRate;
    }
}
