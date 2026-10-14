package com.acme.finance.leasing.paymentschedule.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledPaymentScheduleRecordViews {
    private ScheduledPaymentScheduleRecordViews() {}

    public static ScheduledPaymentScheduleRecordView toScheduledPaymentScheduleRecordView(ScheduledPaymentScheduleRecord item) {
        return new ScheduledPaymentScheduleRecordView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                Text.truncate(item.getCounterparty(), 64),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                item.getSource(),
                Integer.toString(item.getBookingDate()),
                item.getDescription(),
                Integer.toString(item.getAttempts()),
                item.getInvoiceRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledPaymentScheduleRecordView> toScheduledPaymentScheduleRecordViews(List<ScheduledPaymentScheduleRecord> items) {
        List<ScheduledPaymentScheduleRecordView> views = new ArrayList<>();
        for (ScheduledPaymentScheduleRecord item : items) {
            views.add(toScheduledPaymentScheduleRecordView(item));
        }
        return views;
    }

    public static double sumScheduledPaymentScheduleRecordView(ScheduledPaymentScheduleRecordView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedRate = Double.parseDouble(view.rate());
        double parsedDiscount = Double.parseDouble(view.discount());
        return (double) parsedRetries + parsedRate + parsedDiscount;
    }
}
