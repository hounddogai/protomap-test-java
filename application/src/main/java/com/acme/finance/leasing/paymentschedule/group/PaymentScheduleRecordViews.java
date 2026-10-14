package com.acme.finance.leasing.paymentschedule.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PaymentScheduleRecordViews {
    private PaymentScheduleRecordViews() {}

    public static PaymentScheduleRecordView toPaymentScheduleRecordView(PaymentScheduleRecord item) {
        return new PaymentScheduleRecordView(
                item.getCode(),
                item.getLabel(),
                item.getInvoiceRef(),
                Text.truncate(item.getCountry(), 40),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PaymentScheduleRecordView> toPaymentScheduleRecordViews(List<PaymentScheduleRecord> items) {
        List<PaymentScheduleRecordView> views = new ArrayList<>();
        for (PaymentScheduleRecord item : items) {
            views.add(toPaymentScheduleRecordView(item));
        }
        return views;
    }

    public static double sumPaymentScheduleRecordView(PaymentScheduleRecordView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedMinimum = Double.parseDouble(view.minimum());
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        return parsedBudget + parsedMinimum + parsedThreshold;
    }
}
