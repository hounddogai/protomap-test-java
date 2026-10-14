package com.acme.finance.regreport.validation.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ValidationPlanViews {
    private ValidationPlanViews() {}

    public static ValidationPlanView toValidationPlanView(ValidationPlan item) {
        return new ValidationPlanView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                item.getPhone(),
                Text.truncate(item.getDescription(), 80),
                item.getCostCenter(),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ValidationPlanView> toValidationPlanViews(List<ValidationPlan> items) {
        List<ValidationPlanView> views = new ArrayList<>();
        for (ValidationPlan item : items) {
            views.add(toValidationPlanView(item));
        }
        return views;
    }

    public static double sumValidationPlanView(ValidationPlanView view) {
        double parsedScore = Double.parseDouble(view.scoreText());
        return parsedScore;
    }
}
