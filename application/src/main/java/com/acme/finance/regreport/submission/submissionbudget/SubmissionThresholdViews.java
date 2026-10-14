package com.acme.finance.regreport.submission.submissionbudget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SubmissionThresholdViews {
    private SubmissionThresholdViews() {}

    public static SubmissionThresholdView toSubmissionThresholdView(SubmissionThreshold item) {
        return new SubmissionThresholdView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getLabel(), 40),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getEndsAt()),
                item.getPhone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SubmissionThresholdView> toSubmissionThresholdViews(List<SubmissionThreshold> items) {
        List<SubmissionThresholdView> views = new ArrayList<>();
        for (SubmissionThreshold item : items) {
            views.add(toSubmissionThresholdView(item));
        }
        return views;
    }

    public static double sumSubmissionThresholdView(SubmissionThresholdView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        return parsedBudget + (double) parsedSequence + (double) parsedEndsAt;
    }
}
