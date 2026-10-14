package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedValidationTemplateViews {
    private WeightedValidationTemplateViews() {}

    public static WeightedValidationTemplateView toWeightedValidationTemplateView(WeightedValidationTemplate item) {
        return new WeightedValidationTemplateView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                String.valueOf(item.isPinned()),
                item.getChannel(),
                Integer.toString(item.getStartsAt()),
                Text.truncate(item.getRegion(), 64),
                item.getExternalRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedValidationTemplateView> toWeightedValidationTemplateViews(List<WeightedValidationTemplate> items) {
        List<WeightedValidationTemplateView> views = new ArrayList<>();
        for (WeightedValidationTemplate item : items) {
            views.add(toWeightedValidationTemplateView(item));
        }
        return views;
    }

    public static double sumWeightedValidationTemplateView(WeightedValidationTemplateView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        return (double) parsedStartsAt;
    }
}
