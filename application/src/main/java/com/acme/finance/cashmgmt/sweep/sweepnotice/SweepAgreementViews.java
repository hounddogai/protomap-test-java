package com.acme.finance.cashmgmt.sweep.sweepnotice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SweepAgreementViews {
    private SweepAgreementViews() {}

    public static SweepAgreementView toSweepAgreementView(SweepAgreement item) {
        return new SweepAgreementView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getLabel(), 120),
                Text.truncate(item.getInvoiceRef(), 40),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getVersion()),
                item.getName(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SweepAgreementView> toSweepAgreementViews(List<SweepAgreement> items) {
        List<SweepAgreementView> views = new ArrayList<>();
        for (SweepAgreement item : items) {
            views.add(toSweepAgreementView(item));
        }
        return views;
    }

    public static double sumSweepAgreementView(SweepAgreementView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        double parsedDiscount = Double.parseDouble(view.discountText());
        return parsedFloorValue + (double) parsedBookingDate + parsedDiscount;
    }
}
