package com.acme.finance.taxops.filing.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingReservationViews {
    private FilingReservationViews() {}

    public static FilingReservationView toFilingReservationView(FilingReservation item) {
        return new FilingReservationView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getLabel(), 64),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.isArchived()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingReservationView> toFilingReservationViews(List<FilingReservation> items) {
        List<FilingReservationView> views = new ArrayList<>();
        for (FilingReservation item : items) {
            views.add(toFilingReservationView(item));
        }
        return views;
    }

    public static double sumFilingReservationView(FilingReservationView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedMaximum = Double.parseDouble(view.maximumText());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        return (double) parsedCreatedAt + parsedMaximum + parsedApprovalLimit;
    }
}
