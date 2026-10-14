package com.acme.finance.regreport.attestation.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AttestationSlotViews {
    private AttestationSlotViews() {}

    public static AttestationSlotView toAttestationSlotView(AttestationSlot item) {
        return new AttestationSlotView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getNotes(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AttestationSlotView> toAttestationSlotViews(List<AttestationSlot> items) {
        List<AttestationSlotView> views = new ArrayList<>();
        for (AttestationSlot item : items) {
            views.add(toAttestationSlotView(item));
        }
        return views;
    }

    public static double sumAttestationSlotView(AttestationSlotView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedBudget = Double.parseDouble(view.budgetText());
        return (double) parsedBookingDate + (double) parsedLimit + parsedBudget;
    }
}
