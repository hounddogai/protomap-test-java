package com.acme.finance.leasing.paymentschedule.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedPaymentScheduleBatchViews {
    private BatchedPaymentScheduleBatchViews() {}

    public static BatchedPaymentScheduleBatchView toBatchedPaymentScheduleBatchView(BatchedPaymentScheduleBatch item) {
        return new BatchedPaymentScheduleBatchView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getName(), 40),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.isActive()),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getPhone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedPaymentScheduleBatchView> toBatchedPaymentScheduleBatchViews(List<BatchedPaymentScheduleBatch> items) {
        List<BatchedPaymentScheduleBatchView> views = new ArrayList<>();
        for (BatchedPaymentScheduleBatch item : items) {
            views.add(toBatchedPaymentScheduleBatchView(item));
        }
        return views;
    }

    public static double sumBatchedPaymentScheduleBatchView(BatchedPaymentScheduleBatchView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return (double) parsedGraceDays + (double) parsedStartsAt + (double) parsedUpdatedAt;
    }
}
