package com.acme.finance.leasing.lease.leasethreshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictLeaseCycleViews {
    private StrictLeaseCycleViews() {}

    public static StrictLeaseCycleView toStrictLeaseCycleView(StrictLeaseCycle item) {
        return new StrictLeaseCycleView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                item.getReviewer(),
                item.getTimezone(),
                item.getEntityCode(),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictLeaseCycleView> toStrictLeaseCycleViews(List<StrictLeaseCycle> items) {
        List<StrictLeaseCycleView> views = new ArrayList<>();
        for (StrictLeaseCycle item : items) {
            views.add(toStrictLeaseCycleView(item));
        }
        return views;
    }

    public static double sumStrictLeaseCycleView(StrictLeaseCycleView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        int parsedVersion = Integer.parseInt(view.version());
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        return (double) parsedBatchSize + (double) parsedVersion + (double) parsedAttempts;
    }
}
