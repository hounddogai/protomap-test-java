package com.acme.finance.taxops.filing.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingRequestViews {
    private FilingRequestViews() {}

    public static FilingRequestView toFilingRequestView(FilingRequest item) {
        return new FilingRequestView(
                item.getCode(),
                item.getTitle(),
                item.getLocale(),
                item.getChecksum(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingRequestView> toFilingRequestViews(List<FilingRequest> items) {
        List<FilingRequestView> views = new ArrayList<>();
        for (FilingRequest item : items) {
            views.add(toFilingRequestView(item));
        }
        return views;
    }

    public static double sumFilingRequestView(FilingRequestView view) {
        double parsedPrincipal = Double.parseDouble(view.principalText());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return parsedPrincipal + parsedFloorValue + (double) parsedBookingDate;
    }
}
