package com.acme.finance.taxops.taxlot.exception;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxLotExceptionViews {
    private TaxLotExceptionViews() {}

    public static TaxLotExceptionView toTaxLotExceptionView(TaxLotException item) {
        return new TaxLotExceptionView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getBookingDate()),
                item.getFiscalPeriod(),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getRevision()),
                item.getReviewer(),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxLotExceptionView> toTaxLotExceptionViews(List<TaxLotException> items) {
        List<TaxLotExceptionView> views = new ArrayList<>();
        for (TaxLotException item : items) {
            views.add(toTaxLotExceptionView(item));
        }
        return views;
    }

    public static double sumTaxLotExceptionView(TaxLotExceptionView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return (double) parsedBookingDate + parsedExposure + (double) parsedStartsAt;
    }
}
