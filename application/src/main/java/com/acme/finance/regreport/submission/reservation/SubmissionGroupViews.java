package com.acme.finance.regreport.submission.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SubmissionGroupViews {
    private SubmissionGroupViews() {}

    public static SubmissionGroupView toSubmissionGroupView(SubmissionGroup item) {
        return new SubmissionGroupView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getNotes(), 40),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Text.truncate(item.getLabel(), 40),
                Text.truncate(item.getSource(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SubmissionGroupView> toSubmissionGroupViews(List<SubmissionGroup> items) {
        List<SubmissionGroupView> views = new ArrayList<>();
        for (SubmissionGroup item : items) {
            views.add(toSubmissionGroupView(item));
        }
        return views;
    }

    public static double sumSubmissionGroupView(SubmissionGroupView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        return parsedWeight;
    }
}
