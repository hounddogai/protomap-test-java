package com.acme.finance.regreport.validation.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ValidationMilestoneViews {
    private ValidationMilestoneViews() {}

    public static ValidationMilestoneView toValidationMilestoneView(ValidationMilestone item) {
        return new ValidationMilestoneView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getExternalRef(),
                item.getPhone(),
                Integer.toString(item.getValueDate()),
                Text.truncate(item.getTitle(), 80),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ValidationMilestoneView> toValidationMilestoneViews(List<ValidationMilestone> items) {
        List<ValidationMilestoneView> views = new ArrayList<>();
        for (ValidationMilestone item : items) {
            views.add(toValidationMilestoneView(item));
        }
        return views;
    }

    public static double sumValidationMilestoneView(ValidationMilestoneView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        return parsedMinimum + parsedRatio + (double) parsedValueDate;
    }
}
