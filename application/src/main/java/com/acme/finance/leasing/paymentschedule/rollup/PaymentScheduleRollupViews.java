package com.acme.finance.leasing.paymentschedule.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PaymentScheduleRollupViews {
    private PaymentScheduleRollupViews() {}

    public static PaymentScheduleRollupView toPaymentScheduleRollupView(PaymentScheduleRollup item) {
        return new PaymentScheduleRollupView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getSegment(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PaymentScheduleRollupView> toPaymentScheduleRollupViews(List<PaymentScheduleRollup> items) {
        List<PaymentScheduleRollupView> views = new ArrayList<>();
        for (PaymentScheduleRollup item : items) {
            views.add(toPaymentScheduleRollupView(item));
        }
        return views;
    }

    public static double sumPaymentScheduleRollupView(PaymentScheduleRollupView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        double parsedMargin = Double.parseDouble(view.margin());
        return parsedInterestRate + parsedFloorValue + parsedMargin;
    }
}
