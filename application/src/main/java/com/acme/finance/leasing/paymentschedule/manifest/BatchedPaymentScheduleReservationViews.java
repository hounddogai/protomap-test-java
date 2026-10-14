package com.acme.finance.leasing.paymentschedule.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedPaymentScheduleReservationViews {
    private BatchedPaymentScheduleReservationViews() {}

    public static BatchedPaymentScheduleReservationView toBatchedPaymentScheduleReservationView(BatchedPaymentScheduleReservation item) {
        return new BatchedPaymentScheduleReservationView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getGraceDays()),
                Text.truncate(item.getLocale(), 40),
                String.valueOf(item.isApproved()),
                String.valueOf(item.isActive()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedPaymentScheduleReservationView> toBatchedPaymentScheduleReservationViews(List<BatchedPaymentScheduleReservation> items) {
        List<BatchedPaymentScheduleReservationView> views = new ArrayList<>();
        for (BatchedPaymentScheduleReservation item : items) {
            views.add(toBatchedPaymentScheduleReservationView(item));
        }
        return views;
    }

    public static double sumBatchedPaymentScheduleReservationView(BatchedPaymentScheduleReservationView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return (double) parsedBatchSize + (double) parsedGraceDays;
    }
}
