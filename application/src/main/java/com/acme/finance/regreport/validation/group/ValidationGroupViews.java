package com.acme.finance.regreport.validation.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ValidationGroupViews {
    private ValidationGroupViews() {}

    public static ValidationGroupView toValidationGroupView(ValidationGroup item) {
        return new ValidationGroupView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getName(), 120),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.isArchived()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ValidationGroupView> toValidationGroupViews(List<ValidationGroup> items) {
        List<ValidationGroupView> views = new ArrayList<>();
        for (ValidationGroup item : items) {
            views.add(toValidationGroupView(item));
        }
        return views;
    }

    public static double sumValidationGroupView(ValidationGroupView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return parsedCeiling;
    }
}
