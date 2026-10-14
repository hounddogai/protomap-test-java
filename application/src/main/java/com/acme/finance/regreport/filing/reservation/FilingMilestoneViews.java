package com.acme.finance.regreport.filing.reservation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingMilestoneViews {
    private FilingMilestoneViews() {}

    public static FilingMilestoneView toFilingMilestoneView(FilingMilestone item) {
        return new FilingMilestoneView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getQuantity()),
                item.getTimezone(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getReviewer(),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingMilestoneView> toFilingMilestoneViews(List<FilingMilestone> items) {
        List<FilingMilestoneView> views = new ArrayList<>();
        for (FilingMilestone item : items) {
            views.add(toFilingMilestoneView(item));
        }
        return views;
    }

    public static double sumFilingMilestoneView(FilingMilestoneView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return parsedPrincipal + (double) parsedQuantity + parsedFxRate;
    }
}
