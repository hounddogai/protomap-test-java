package com.acme.finance.regreport.submission.submissionrequest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictSubmissionRequestViews {
    private StrictSubmissionRequestViews() {}

    public static StrictSubmissionRequestView toStrictSubmissionRequestView(StrictSubmissionRequest item) {
        return new StrictSubmissionRequestView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getTenorDays()),
                item.getReviewer(),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.isActive()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictSubmissionRequestView> toStrictSubmissionRequestViews(List<StrictSubmissionRequest> items) {
        List<StrictSubmissionRequestView> views = new ArrayList<>();
        for (StrictSubmissionRequest item : items) {
            views.add(toStrictSubmissionRequestView(item));
        }
        return views;
    }

    public static double sumStrictSubmissionRequestView(StrictSubmissionRequestView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        return (double) parsedRetries + (double) parsedTenorDays + (double) parsedGraceDays;
    }
}
