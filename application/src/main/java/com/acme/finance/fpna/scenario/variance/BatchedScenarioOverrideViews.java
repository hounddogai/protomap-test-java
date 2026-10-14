package com.acme.finance.fpna.scenario.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedScenarioOverrideViews {
    private BatchedScenarioOverrideViews() {}

    public static BatchedScenarioOverrideView toBatchedScenarioOverrideView(BatchedScenarioOverride item) {
        return new BatchedScenarioOverrideView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                Integer.toString(item.getBookingDate()),
                item.getCategory(),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getDurationMinutes()),
                Text.truncate(item.getFiscalPeriod(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedScenarioOverrideView> toBatchedScenarioOverrideViews(List<BatchedScenarioOverride> items) {
        List<BatchedScenarioOverrideView> views = new ArrayList<>();
        for (BatchedScenarioOverride item : items) {
            views.add(toBatchedScenarioOverrideView(item));
        }
        return views;
    }

    public static double sumBatchedScenarioOverrideView(BatchedScenarioOverrideView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        return (double) parsedBookingDate + (double) parsedUpdatedAt + (double) parsedEndsAt;
    }
}
