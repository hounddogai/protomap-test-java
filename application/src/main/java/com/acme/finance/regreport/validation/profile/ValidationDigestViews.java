package com.acme.finance.regreport.validation.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ValidationDigestViews {
    private ValidationDigestViews() {}

    public static ValidationDigestView toValidationDigestView(ValidationDigest item) {
        return new ValidationDigestView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getCountry(),
                Text.truncate(item.getCostCenter(), 80),
                item.getSource(),
                Text.truncate(item.getLabel(), 64),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ValidationDigestView> toValidationDigestViews(List<ValidationDigest> items) {
        List<ValidationDigestView> views = new ArrayList<>();
        for (ValidationDigest item : items) {
            views.add(toValidationDigestView(item));
        }
        return views;
    }

    public static double sumValidationDigestView(ValidationDigestView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedRetries = Integer.parseInt(view.retriesText());
        double parsedCost = Double.parseDouble(view.costText());
        return (double) parsedRevision + (double) parsedRetries + parsedCost;
    }
}
