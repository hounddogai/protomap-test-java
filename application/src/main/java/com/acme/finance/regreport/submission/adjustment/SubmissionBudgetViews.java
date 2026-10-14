package com.acme.finance.regreport.submission.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SubmissionBudgetViews {
    private SubmissionBudgetViews() {}

    public static SubmissionBudgetView toSubmissionBudgetView(SubmissionBudget item) {
        return new SubmissionBudgetView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SubmissionBudgetView> toSubmissionBudgetViews(List<SubmissionBudget> items) {
        List<SubmissionBudgetView> views = new ArrayList<>();
        for (SubmissionBudget item : items) {
            views.add(toSubmissionBudgetView(item));
        }
        return views;
    }

    public static double sumSubmissionBudgetView(SubmissionBudgetView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        return (double) parsedStartsAt + parsedMargin + (double) parsedValueDate;
    }
}
