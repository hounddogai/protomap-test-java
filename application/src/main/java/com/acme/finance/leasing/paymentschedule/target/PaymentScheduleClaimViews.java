package com.acme.finance.leasing.paymentschedule.target;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PaymentScheduleClaimViews {
    private PaymentScheduleClaimViews() {}

    public static PaymentScheduleClaimView toPaymentScheduleClaimView(PaymentScheduleClaim item) {
        return new PaymentScheduleClaimView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PaymentScheduleClaimView> toPaymentScheduleClaimViews(List<PaymentScheduleClaim> items) {
        List<PaymentScheduleClaimView> views = new ArrayList<>();
        for (PaymentScheduleClaim item : items) {
            views.add(toPaymentScheduleClaimView(item));
        }
        return views;
    }

    public static double sumPaymentScheduleClaimView(PaymentScheduleClaimView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return (double) parsedBookingDate + parsedInterestRate + (double) parsedGraceDays;
    }
}
