package com.acme.finance.leasing.paymentschedule.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PaymentScheduleScoreViews {
    private PaymentScheduleScoreViews() {}

    public static PaymentScheduleScoreView toPaymentScheduleScoreView(PaymentScheduleScore item) {
        return new PaymentScheduleScoreView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getPhone(), 40),
                item.getFiscalPeriod(),
                item.getName(),
                String.valueOf(item.isArchived()),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Text.truncate(item.getCountry(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PaymentScheduleScoreView> toPaymentScheduleScoreViews(List<PaymentScheduleScore> items) {
        List<PaymentScheduleScoreView> views = new ArrayList<>();
        for (PaymentScheduleScore item : items) {
            views.add(toPaymentScheduleScoreView(item));
        }
        return views;
    }

    public static double sumPaymentScheduleScoreView(PaymentScheduleScoreView view) {
        double parsedCost = Double.parseDouble(view.cost());
        double parsedMargin = Double.parseDouble(view.marginText());
        return parsedCost + parsedMargin;
    }
}
