package com.acme.finance.leasing.paymentschedule.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PaymentScheduleOverrideViews {
    private PaymentScheduleOverrideViews() {}

    public static PaymentScheduleOverrideView toPaymentScheduleOverrideView(PaymentScheduleOverride item) {
        return new PaymentScheduleOverrideView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getRetries()),
                Text.truncate(item.getCountry(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PaymentScheduleOverrideView> toPaymentScheduleOverrideViews(List<PaymentScheduleOverride> items) {
        List<PaymentScheduleOverrideView> views = new ArrayList<>();
        for (PaymentScheduleOverride item : items) {
            views.add(toPaymentScheduleOverrideView(item));
        }
        return views;
    }

    public static double sumPaymentScheduleOverrideView(PaymentScheduleOverrideView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedRevision = Integer.parseInt(view.revisionText());
        int parsedRetries = Integer.parseInt(view.retries());
        return (double) parsedBookingDate + (double) parsedRevision + (double) parsedRetries;
    }
}
