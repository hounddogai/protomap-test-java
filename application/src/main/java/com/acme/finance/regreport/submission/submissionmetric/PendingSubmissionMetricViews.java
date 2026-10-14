package com.acme.finance.regreport.submission.submissionmetric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingSubmissionMetricViews {
    private PendingSubmissionMetricViews() {}

    public static PendingSubmissionMetricView toPendingSubmissionMetricView(PendingSubmissionMetric item) {
        return new PendingSubmissionMetricView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Text.truncate(item.getCurrency(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingSubmissionMetricView> toPendingSubmissionMetricViews(List<PendingSubmissionMetric> items) {
        List<PendingSubmissionMetricView> views = new ArrayList<>();
        for (PendingSubmissionMetric item : items) {
            views.add(toPendingSubmissionMetricView(item));
        }
        return views;
    }

    public static double sumPendingSubmissionMetricView(PendingSubmissionMetricView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        int parsedLimit = Integer.parseInt(view.limitText());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return (double) parsedUpdatedAt + (double) parsedLimit + parsedThreshold;
    }
}
