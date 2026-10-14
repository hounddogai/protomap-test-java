package com.acme.finance.leasing.paymentschedule.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PaymentScheduleEntryViews {
    private PaymentScheduleEntryViews() {}

    public static PaymentScheduleEntryView toPaymentScheduleEntryView(PaymentScheduleEntry item) {
        return new PaymentScheduleEntryView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getName(), 80),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getChannel(),
                Text.truncate(item.getSource(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PaymentScheduleEntryView> toPaymentScheduleEntryViews(List<PaymentScheduleEntry> items) {
        List<PaymentScheduleEntryView> views = new ArrayList<>();
        for (PaymentScheduleEntry item : items) {
            views.add(toPaymentScheduleEntryView(item));
        }
        return views;
    }

    public static double sumPaymentScheduleEntryView(PaymentScheduleEntryView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return parsedTaxRate + parsedThreshold;
    }
}
