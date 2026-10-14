package com.acme.finance.closeops.accrual.accrualledger;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalAccrualAssignmentViews {
    private SeasonalAccrualAssignmentViews() {}

    public static SeasonalAccrualAssignmentView toSeasonalAccrualAssignmentView(SeasonalAccrualAssignment item) {
        return new SeasonalAccrualAssignmentView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalAccrualAssignmentView> toSeasonalAccrualAssignmentViews(List<SeasonalAccrualAssignment> items) {
        List<SeasonalAccrualAssignmentView> views = new ArrayList<>();
        for (SeasonalAccrualAssignment item : items) {
            views.add(toSeasonalAccrualAssignmentView(item));
        }
        return views;
    }

    public static double sumSeasonalAccrualAssignmentView(SeasonalAccrualAssignmentView view) {
        double parsedExposure = Double.parseDouble(view.exposureText());
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        return parsedExposure + parsedBudget + (double) parsedBookingDate;
    }
}
