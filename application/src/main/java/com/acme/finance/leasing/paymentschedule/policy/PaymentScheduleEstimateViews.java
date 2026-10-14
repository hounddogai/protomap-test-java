package com.acme.finance.leasing.paymentschedule.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PaymentScheduleEstimateViews {
    private PaymentScheduleEstimateViews() {}

    public static PaymentScheduleEstimateView toPaymentScheduleEstimateView(PaymentScheduleEstimate item) {
        return new PaymentScheduleEstimateView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                item.getEntityCode(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getName(),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getGraceDays()),
                Text.truncate(item.getTitle(), 120),
                Integer.toString(item.getLimit()),
                item.getDescription(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PaymentScheduleEstimateView> toPaymentScheduleEstimateViews(List<PaymentScheduleEstimate> items) {
        List<PaymentScheduleEstimateView> views = new ArrayList<>();
        for (PaymentScheduleEstimate item : items) {
            views.add(toPaymentScheduleEstimateView(item));
        }
        return views;
    }

    public static double sumPaymentScheduleEstimateView(PaymentScheduleEstimateView view) {
        double parsedCost = Double.parseDouble(view.costText());
        int parsedVersion = Integer.parseInt(view.versionText());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return parsedCost + (double) parsedVersion + (double) parsedGraceDays;
    }
}
