package com.acme.finance.leasing.paymentschedule.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PaymentScheduleReservationViews {
    private PaymentScheduleReservationViews() {}

    public static PaymentScheduleReservationView toPaymentScheduleReservationView(PaymentScheduleReservation item) {
        return new PaymentScheduleReservationView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                item.getFiscalPeriod(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getLabel(),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getGraceDays()),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PaymentScheduleReservationView> toPaymentScheduleReservationViews(List<PaymentScheduleReservation> items) {
        List<PaymentScheduleReservationView> views = new ArrayList<>();
        for (PaymentScheduleReservation item : items) {
            views.add(toPaymentScheduleReservationView(item));
        }
        return views;
    }

    public static double sumPaymentScheduleReservationView(PaymentScheduleReservationView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return parsedCeiling + (double) parsedRetries + parsedPrincipal;
    }
}
