package com.acme.finance.regreport.submission.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SubmissionSummaryViews {
    private SubmissionSummaryViews() {}

    public static SubmissionSummaryView toSubmissionSummaryView(SubmissionSummary item) {
        return new SubmissionSummaryView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                Integer.toString(item.getGraceDays()),
                item.getCurrency(),
                Integer.toString(item.getBookingDate()),
                Text.truncate(item.getTitle(), 40),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getCostCenter(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SubmissionSummaryView> toSubmissionSummaryViews(List<SubmissionSummary> items) {
        List<SubmissionSummaryView> views = new ArrayList<>();
        for (SubmissionSummary item : items) {
            views.add(toSubmissionSummaryView(item));
        }
        return views;
    }

    public static double sumSubmissionSummaryView(SubmissionSummaryView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return (double) parsedGraceDays + (double) parsedBookingDate + parsedMinimum;
    }
}
