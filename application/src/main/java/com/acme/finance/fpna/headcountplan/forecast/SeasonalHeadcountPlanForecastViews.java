package com.acme.finance.fpna.headcountplan.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalHeadcountPlanForecastViews {
    private SeasonalHeadcountPlanForecastViews() {}

    public static SeasonalHeadcountPlanForecastView toSeasonalHeadcountPlanForecastView(SeasonalHeadcountPlanForecast item) {
        return new SeasonalHeadcountPlanForecastView(
                item.getCode(),
                item.getName(),
                item.getCountry(),
                item.getInvoiceRef(),
                item.getNotes(),
                Text.truncate(item.getSource(), 80),
                item.getEntityCode(),
                item.getTitle(),
                Text.truncate(item.getDescription(), 80),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalHeadcountPlanForecastView> toSeasonalHeadcountPlanForecastViews(List<SeasonalHeadcountPlanForecast> items) {
        List<SeasonalHeadcountPlanForecastView> views = new ArrayList<>();
        for (SeasonalHeadcountPlanForecast item : items) {
            views.add(toSeasonalHeadcountPlanForecastView(item));
        }
        return views;
    }

    public static double sumSeasonalHeadcountPlanForecastView(SeasonalHeadcountPlanForecastView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedAmount;
    }
}
