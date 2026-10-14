package com.acme.finance.regreport.filing.score;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingAssignmentViews {
    private FilingAssignmentViews() {}

    public static FilingAssignmentView toFilingAssignmentView(FilingAssignment item) {
        return new FilingAssignmentView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getCapacity()),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingAssignmentView> toFilingAssignmentViews(List<FilingAssignment> items) {
        List<FilingAssignmentView> views = new ArrayList<>();
        for (FilingAssignment item : items) {
            views.add(toFilingAssignmentView(item));
        }
        return views;
    }

    public static double sumFilingAssignmentView(FilingAssignmentView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return (double) parsedBookingDate + parsedMargin + (double) parsedCapacity;
    }
}
