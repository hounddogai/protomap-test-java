package com.acme.finance.regreport.statutoryreturn.template;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnTemplateViews {
    private StatutoryReturnTemplateViews() {}

    public static StatutoryReturnTemplateView toStatutoryReturnTemplateView(StatutoryReturnTemplate item) {
        return new StatutoryReturnTemplateView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getPriority()),
                item.getEntityCode(),
                Integer.toString(item.getRetries()),
                item.getSummary(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StatutoryReturnTemplateView> toStatutoryReturnTemplateViews(List<StatutoryReturnTemplate> items) {
        List<StatutoryReturnTemplateView> views = new ArrayList<>();
        for (StatutoryReturnTemplate item : items) {
            views.add(toStatutoryReturnTemplateView(item));
        }
        return views;
    }

    public static double sumStatutoryReturnTemplateView(StatutoryReturnTemplateView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return (double) parsedPriority + (double) parsedRetries + parsedThreshold;
    }
}
