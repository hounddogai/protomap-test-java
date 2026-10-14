package com.acme.finance.regreport.filing.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingBatchViews {
    private FilingBatchViews() {}

    public static FilingBatchView toFilingBatchView(FilingBatch item) {
        return new FilingBatchView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                String.valueOf(item.isApproved()),
                item.getRegion(),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getAttempts()),
                Text.truncate(item.getOwnerId(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingBatchView> toFilingBatchViews(List<FilingBatch> items) {
        List<FilingBatchView> views = new ArrayList<>();
        for (FilingBatch item : items) {
            views.add(toFilingBatchView(item));
        }
        return views;
    }

    public static double sumFilingBatchView(FilingBatchView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return (double) parsedGraceDays + (double) parsedAttempts;
    }
}
