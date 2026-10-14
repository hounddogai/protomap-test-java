package com.acme.finance.spendctl.vendorspend.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalVendorSpendReservationViews {
    private RegionalVendorSpendReservationViews() {}

    public static RegionalVendorSpendReservationView toRegionalVendorSpendReservationView(RegionalVendorSpendReservation item) {
        return new RegionalVendorSpendReservationView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getName(), 80),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getValueDate()),
                item.getInvoiceRef(),
                Integer.toString(item.getBatchSize()),
                item.getRegion(),
                item.getSummary(),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalVendorSpendReservationView> toRegionalVendorSpendReservationViews(List<RegionalVendorSpendReservation> items) {
        List<RegionalVendorSpendReservationView> views = new ArrayList<>();
        for (RegionalVendorSpendReservation item : items) {
            views.add(toRegionalVendorSpendReservationView(item));
        }
        return views;
    }

    public static double sumRegionalVendorSpendReservationView(RegionalVendorSpendReservationView view) {
        double parsedWeight = Double.parseDouble(view.weightText());
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return parsedWeight + (double) parsedValueDate + (double) parsedBatchSize;
    }
}
