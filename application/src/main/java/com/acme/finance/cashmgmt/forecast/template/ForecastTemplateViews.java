package com.acme.finance.cashmgmt.forecast.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ForecastTemplateViews {
    private ForecastTemplateViews() {}

    public static ForecastTemplateView toForecastTemplateView(ForecastTemplate item) {
        return new ForecastTemplateView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getEntityCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ForecastTemplateView> toForecastTemplateViews(List<ForecastTemplate> items) {
        List<ForecastTemplateView> views = new ArrayList<>();
        for (ForecastTemplate item : items) {
            views.add(toForecastTemplateView(item));
        }
        return views;
    }

    public static double sumForecastTemplateView(ForecastTemplateView view) {
        int parsedSequence = Integer.parseInt(view.sequenceText());
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        return (double) parsedSequence + parsedPrincipal + parsedMinimum;
    }
}
