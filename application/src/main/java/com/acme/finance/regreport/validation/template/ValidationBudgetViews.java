package com.acme.finance.regreport.validation.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ValidationBudgetViews {
    private ValidationBudgetViews() {}

    public static ValidationBudgetView toValidationBudgetView(ValidationBudget item) {
        return new ValidationBudgetView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getPhone(),
                Integer.toString(item.getGraceDays()),
                Text.truncate(item.getUnit(), 64),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ValidationBudgetView> toValidationBudgetViews(List<ValidationBudget> items) {
        List<ValidationBudgetView> views = new ArrayList<>();
        for (ValidationBudget item : items) {
            views.add(toValidationBudgetView(item));
        }
        return views;
    }

    public static double sumValidationBudgetView(ValidationBudgetView view) {
        double parsedScore = Double.parseDouble(view.scoreText());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedBudget = Double.parseDouble(view.budget());
        return parsedScore + (double) parsedGraceDays + parsedBudget;
    }
}
