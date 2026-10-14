package com.acme.finance.regreport.validation.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ValidationPreferenceViews {
    private ValidationPreferenceViews() {}

    public static ValidationPreferenceView toValidationPreferenceView(ValidationPreference item) {
        return new ValidationPreferenceView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Text.truncate(item.getChecksum(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ValidationPreferenceView> toValidationPreferenceViews(List<ValidationPreference> items) {
        List<ValidationPreferenceView> views = new ArrayList<>();
        for (ValidationPreference item : items) {
            views.add(toValidationPreferenceView(item));
        }
        return views;
    }

    public static double sumValidationPreferenceView(ValidationPreferenceView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return (double) parsedUpdatedAt + parsedInterestRate;
    }
}
