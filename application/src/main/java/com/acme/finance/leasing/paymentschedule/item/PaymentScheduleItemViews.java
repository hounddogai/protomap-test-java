package com.acme.finance.leasing.paymentschedule.item;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PaymentScheduleItemViews {
    private PaymentScheduleItemViews() {}

    public static PaymentScheduleItemView toPaymentScheduleItemView(PaymentScheduleItem item) {
        return new PaymentScheduleItemView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getCostCenter(), 64),
                Integer.toString(item.getVersion()),
                Text.truncate(item.getCategory(), 40),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PaymentScheduleItemView> toPaymentScheduleItemViews(List<PaymentScheduleItem> items) {
        List<PaymentScheduleItemView> views = new ArrayList<>();
        for (PaymentScheduleItem item : items) {
            views.add(toPaymentScheduleItemView(item));
        }
        return views;
    }

    public static double sumPaymentScheduleItemView(PaymentScheduleItemView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        double parsedScore = Double.parseDouble(view.scoreText());
        double parsedMargin = Double.parseDouble(view.margin());
        return (double) parsedVersion + parsedScore + parsedMargin;
    }
}
