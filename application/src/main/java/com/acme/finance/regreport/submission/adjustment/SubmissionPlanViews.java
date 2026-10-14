package com.acme.finance.regreport.submission.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SubmissionPlanViews {
    private SubmissionPlanViews() {}

    public static SubmissionPlanView toSubmissionPlanView(SubmissionPlan item) {
        return new SubmissionPlanView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getVersion()),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getName(),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SubmissionPlanView> toSubmissionPlanViews(List<SubmissionPlan> items) {
        List<SubmissionPlanView> views = new ArrayList<>();
        for (SubmissionPlan item : items) {
            views.add(toSubmissionPlanView(item));
        }
        return views;
    }

    public static double sumSubmissionPlanView(SubmissionPlanView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedVersion = Integer.parseInt(view.version());
        double parsedWeight = Double.parseDouble(view.weight());
        return parsedInterestRate + (double) parsedVersion + parsedWeight;
    }
}
