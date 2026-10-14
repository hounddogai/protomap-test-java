package com.acme.finance.leasing.paymentschedule.scheduleslot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PaymentSchedulePlanViews {
    private PaymentSchedulePlanViews() {}

    public static PaymentSchedulePlanView toPaymentSchedulePlanView(PaymentSchedulePlan item) {
        return new PaymentSchedulePlanView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getTenorDays()),
                Text.truncate(item.getDescription(), 64),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PaymentSchedulePlanView> toPaymentSchedulePlanViews(List<PaymentSchedulePlan> items) {
        List<PaymentSchedulePlanView> views = new ArrayList<>();
        for (PaymentSchedulePlan item : items) {
            views.add(toPaymentSchedulePlanView(item));
        }
        return views;
    }

    public static double sumPaymentSchedulePlanView(PaymentSchedulePlanView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedRatio = Double.parseDouble(view.ratio());
        return parsedWeight + parsedFxRate + parsedRatio;
    }
}
