package com.acme.finance.revrec.schedule.pendingschedulebatch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedScheduleClaimViews {
    private BatchedScheduleClaimViews() {}

    public static BatchedScheduleClaimView toBatchedScheduleClaimView(BatchedScheduleClaim item) {
        return new BatchedScheduleClaimView(
                item.getCode(),
                item.getName(),
                item.getSummary(),
                item.getCounterparty(),
                item.getCurrency(),
                Text.truncate(item.getCostCenter(), 64),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedScheduleClaimView> toBatchedScheduleClaimViews(List<BatchedScheduleClaim> items) {
        List<BatchedScheduleClaimView> views = new ArrayList<>();
        for (BatchedScheduleClaim item : items) {
            views.add(toBatchedScheduleClaimView(item));
        }
        return views;
    }

    public static double sumBatchedScheduleClaimView(BatchedScheduleClaimView view) {
        double parsedScore = Double.parseDouble(view.scoreText());
        return parsedScore;
    }
}
