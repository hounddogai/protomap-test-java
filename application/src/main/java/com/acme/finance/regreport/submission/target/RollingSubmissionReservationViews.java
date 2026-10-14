package com.acme.finance.regreport.submission.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingSubmissionReservationViews {
    private RollingSubmissionReservationViews() {}

    public static RollingSubmissionReservationView toRollingSubmissionReservationView(RollingSubmissionReservation item) {
        return new RollingSubmissionReservationView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getUpdatedAt()),
                item.getChannel(),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getVersion()),
                Text.truncate(item.getSummary(), 40),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingSubmissionReservationView> toRollingSubmissionReservationViews(List<RollingSubmissionReservation> items) {
        List<RollingSubmissionReservationView> views = new ArrayList<>();
        for (RollingSubmissionReservation item : items) {
            views.add(toRollingSubmissionReservationView(item));
        }
        return views;
    }

    public static double sumRollingSubmissionReservationView(RollingSubmissionReservationView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedCost = Double.parseDouble(view.cost());
        return (double) parsedUpdatedAt + parsedWeight + parsedCost;
    }
}
