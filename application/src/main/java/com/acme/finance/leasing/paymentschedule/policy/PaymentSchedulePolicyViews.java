package com.acme.finance.leasing.paymentschedule.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PaymentSchedulePolicyViews {
    private PaymentSchedulePolicyViews() {}

    public static PaymentSchedulePolicyView toPaymentSchedulePolicyView(PaymentSchedulePolicy item) {
        return new PaymentSchedulePolicyView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getSource(), 40),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getRegion(),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PaymentSchedulePolicyView> toPaymentSchedulePolicyViews(List<PaymentSchedulePolicy> items) {
        List<PaymentSchedulePolicyView> views = new ArrayList<>();
        for (PaymentSchedulePolicy item : items) {
            views.add(toPaymentSchedulePolicyView(item));
        }
        return views;
    }

    public static double sumPaymentSchedulePolicyView(PaymentSchedulePolicyView view) {
        double parsedMaximum = Double.parseDouble(view.maximum());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return parsedMaximum + (double) parsedBatchSize;
    }
}
