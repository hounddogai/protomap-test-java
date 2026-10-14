package com.acme.finance.revrec.billing.billingsegment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictBillingSlotViews {
    private StrictBillingSlotViews() {}

    public static StrictBillingSlotView toStrictBillingSlotView(StrictBillingSlot item) {
        return new StrictBillingSlotView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getTitle(), 120),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getPriority()),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getRevision()),
                item.getExternalRef(),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictBillingSlotView> toStrictBillingSlotViews(List<StrictBillingSlot> items) {
        List<StrictBillingSlotView> views = new ArrayList<>();
        for (StrictBillingSlot item : items) {
            views.add(toStrictBillingSlotView(item));
        }
        return views;
    }

    public static double sumStrictBillingSlotView(StrictBillingSlotView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        int parsedPriority = Integer.parseInt(view.priority());
        return (double) parsedBatchSize + (double) parsedAttempts + (double) parsedPriority;
    }
}
