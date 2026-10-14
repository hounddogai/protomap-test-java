package com.acme.finance.regreport.submission.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SubmissionMilestoneViews {
    private SubmissionMilestoneViews() {}

    public static SubmissionMilestoneView toSubmissionMilestoneView(SubmissionMilestone item) {
        return new SubmissionMilestoneView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                item.getRegion(),
                item.getCounterparty(),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SubmissionMilestoneView> toSubmissionMilestoneViews(List<SubmissionMilestone> items) {
        List<SubmissionMilestoneView> views = new ArrayList<>();
        for (SubmissionMilestone item : items) {
            views.add(toSubmissionMilestoneView(item));
        }
        return views;
    }

    public static double sumSubmissionMilestoneView(SubmissionMilestoneView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        return (double) parsedPriority;
    }
}
