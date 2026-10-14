package com.acme.finance.regreport.submission.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SubmissionRequestViews {
    private SubmissionRequestViews() {}

    public static SubmissionRequestView toSubmissionRequestView(SubmissionRequest item) {
        return new SubmissionRequestView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                item.getPhone(),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getEndsAt()),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SubmissionRequestView> toSubmissionRequestViews(List<SubmissionRequest> items) {
        List<SubmissionRequestView> views = new ArrayList<>();
        for (SubmissionRequest item : items) {
            views.add(toSubmissionRequestView(item));
        }
        return views;
    }

    public static double sumSubmissionRequestView(SubmissionRequestView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return (double) parsedGraceDays + parsedAmount + (double) parsedWindowDays;
    }
}
