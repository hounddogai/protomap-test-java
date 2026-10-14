package com.acme.finance.regreport.template.templateaudit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplateCycleViews {
    private TemplateCycleViews() {}

    public static TemplateCycleView toTemplateCycleView(TemplateCycle item) {
        return new TemplateCycleView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                Integer.toString(item.getLimit()),
                item.getExternalRef(),
                Integer.toString(item.getPriority()),
                item.getTimezone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TemplateCycleView> toTemplateCycleViews(List<TemplateCycle> items) {
        List<TemplateCycleView> views = new ArrayList<>();
        for (TemplateCycle item : items) {
            views.add(toTemplateCycleView(item));
        }
        return views;
    }

    public static double sumTemplateCycleView(TemplateCycleView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        int parsedPriority = Integer.parseInt(view.priority());
        return (double) parsedLimit + (double) parsedPriority;
    }
}
