package com.acme.finance.regreport.submission.submissionmetric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SubmissionForecastViews {
    private SubmissionForecastViews() {}

    public static SubmissionForecastView toSubmissionForecastView(SubmissionForecast item) {
        return new SubmissionForecastView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getBookingDate()),
                item.getTimezone(),
                Integer.toString(item.getExpiresAt()),
                Text.truncate(item.getLocale(), 40),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SubmissionForecastView> toSubmissionForecastViews(List<SubmissionForecast> items) {
        List<SubmissionForecastView> views = new ArrayList<>();
        for (SubmissionForecast item : items) {
            views.add(toSubmissionForecastView(item));
        }
        return views;
    }

    public static double sumSubmissionForecastView(SubmissionForecastView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        return (double) parsedSequence + (double) parsedBookingDate + (double) parsedExpiresAt;
    }
}
