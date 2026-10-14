package com.acme.finance.regreport.template.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplateMappingViews {
    private TemplateMappingViews() {}

    public static TemplateMappingView toTemplateMappingView(TemplateMapping item) {
        return new TemplateMappingView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                item.getGlAccount(),
                Text.truncate(item.getUnit(), 120),
                Text.truncate(item.getCountry(), 120),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TemplateMappingView> toTemplateMappingViews(List<TemplateMapping> items) {
        List<TemplateMappingView> views = new ArrayList<>();
        for (TemplateMapping item : items) {
            views.add(toTemplateMappingView(item));
        }
        return views;
    }

    public static double sumTemplateMappingView(TemplateMappingView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedQuantity;
    }
}
