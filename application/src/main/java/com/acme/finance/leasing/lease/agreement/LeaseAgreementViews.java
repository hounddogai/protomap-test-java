package com.acme.finance.leasing.lease.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LeaseAgreementViews {
    private LeaseAgreementViews() {}

    public static LeaseAgreementView toLeaseAgreementView(LeaseAgreement item) {
        return new LeaseAgreementView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getBookingDate()),
                item.getNotes(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LeaseAgreementView> toLeaseAgreementViews(List<LeaseAgreement> items) {
        List<LeaseAgreementView> views = new ArrayList<>();
        for (LeaseAgreement item : items) {
            views.add(toLeaseAgreementView(item));
        }
        return views;
    }

    public static double sumLeaseAgreementView(LeaseAgreementView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return (double) parsedAttempts + (double) parsedBookingDate;
    }
}
