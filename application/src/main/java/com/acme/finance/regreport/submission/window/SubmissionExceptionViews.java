package com.acme.finance.regreport.submission.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SubmissionExceptionViews {
    private SubmissionExceptionViews() {}

    public static SubmissionExceptionView toSubmissionExceptionView(SubmissionException item) {
        return new SubmissionExceptionView(
                item.getCode(),
                item.getTitle(),
                item.getExternalRef(),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SubmissionExceptionView> toSubmissionExceptionViews(List<SubmissionException> items) {
        List<SubmissionExceptionView> views = new ArrayList<>();
        for (SubmissionException item : items) {
            views.add(toSubmissionExceptionView(item));
        }
        return views;
    }

    public static double sumSubmissionExceptionView(SubmissionExceptionView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedUpdatedAt + parsedTaxRate;
    }
}
