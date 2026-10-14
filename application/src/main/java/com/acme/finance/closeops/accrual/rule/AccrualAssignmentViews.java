package com.acme.finance.closeops.accrual.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AccrualAssignmentViews {
    private AccrualAssignmentViews() {}

    public static AccrualAssignmentView toAccrualAssignmentView(AccrualAssignment item) {
        return new AccrualAssignmentView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                item.getReviewer(),
                Text.truncate(item.getSummary(), 80),
                Text.truncate(item.getCurrency(), 64),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AccrualAssignmentView> toAccrualAssignmentViews(List<AccrualAssignment> items) {
        List<AccrualAssignmentView> views = new ArrayList<>();
        for (AccrualAssignment item : items) {
            views.add(toAccrualAssignmentView(item));
        }
        return views;
    }

    public static double sumAccrualAssignmentView(AccrualAssignmentView view) {
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return (double) parsedValueDate + parsedMargin + (double) parsedBookingDate;
    }
}
