package com.acme.finance.regreport.submission.milestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SubmissionTemplateViews {
    private SubmissionTemplateViews() {}

    public static SubmissionTemplateView toSubmissionTemplateView(SubmissionTemplate item) {
        return new SubmissionTemplateView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getBookingDate()),
                item.getSource(),
                item.getTimezone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SubmissionTemplateView> toSubmissionTemplateViews(List<SubmissionTemplate> items) {
        List<SubmissionTemplateView> views = new ArrayList<>();
        for (SubmissionTemplate item : items) {
            views.add(toSubmissionTemplateView(item));
        }
        return views;
    }

    public static double sumSubmissionTemplateView(SubmissionTemplateView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedBudget = Double.parseDouble(view.budget());
        return parsedExposure + parsedWeight + parsedBudget;
    }
}
