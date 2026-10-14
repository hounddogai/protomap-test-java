package com.acme.finance.leasing.remeasurement.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientRemeasurementLedgerViews {
    private LenientRemeasurementLedgerViews() {}

    public static LenientRemeasurementLedgerView toLenientRemeasurementLedgerView(LenientRemeasurementLedger item) {
        return new LenientRemeasurementLedgerView(
                item.getCode(),
                item.getLabel(),
                String.valueOf(item.isApproved()),
                Text.truncate(item.getExternalRef(), 80),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getTitle(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientRemeasurementLedgerView> toLenientRemeasurementLedgerViews(List<LenientRemeasurementLedger> items) {
        List<LenientRemeasurementLedgerView> views = new ArrayList<>();
        for (LenientRemeasurementLedger item : items) {
            views.add(toLenientRemeasurementLedgerView(item));
        }
        return views;
    }

    public static double sumLenientRemeasurementLedgerView(LenientRemeasurementLedgerView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedRate = Double.parseDouble(view.rate());
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        return parsedAmount + parsedRate + (double) parsedBookingDate;
    }
}
