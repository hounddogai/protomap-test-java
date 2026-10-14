package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PaymentScheduleBatchViews {
    private PaymentScheduleBatchViews() {}

    public static PaymentScheduleBatchView toPaymentScheduleBatchView(PaymentScheduleBatch item) {
        return new PaymentScheduleBatchView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getName(), 80),
                item.getCategory(),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getUnit(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getNotes(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PaymentScheduleBatchView> toPaymentScheduleBatchViews(List<PaymentScheduleBatch> items) {
        List<PaymentScheduleBatchView> views = new ArrayList<>();
        for (PaymentScheduleBatch item : items) {
            views.add(toPaymentScheduleBatchView(item));
        }
        return views;
    }

    public static double sumPaymentScheduleBatchView(PaymentScheduleBatchView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        double parsedScore = Double.parseDouble(view.score());
        return (double) parsedStartsAt + parsedCeiling + parsedScore;
    }
}
