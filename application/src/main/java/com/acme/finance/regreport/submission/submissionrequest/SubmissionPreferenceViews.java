package com.acme.finance.regreport.submission.submissionrequest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SubmissionPreferenceViews {
    private SubmissionPreferenceViews() {}

    public static SubmissionPreferenceView toSubmissionPreferenceView(SubmissionPreference item) {
        return new SubmissionPreferenceView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getName(), 80),
                item.getFiscalPeriod(),
                item.getTimezone(),
                item.getNotes(),
                Text.truncate(item.getPhone(), 40),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SubmissionPreferenceView> toSubmissionPreferenceViews(List<SubmissionPreference> items) {
        List<SubmissionPreferenceView> views = new ArrayList<>();
        for (SubmissionPreference item : items) {
            views.add(toSubmissionPreferenceView(item));
        }
        return views;
    }

    public static double sumSubmissionPreferenceView(SubmissionPreferenceView view) {
        double parsedScore = Double.parseDouble(view.score());
        return parsedScore;
    }
}
