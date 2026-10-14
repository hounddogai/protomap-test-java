package com.acme.finance.investor.capitalcall.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalCapitalCallTemplateViews {
    private SeasonalCapitalCallTemplateViews() {}

    public static SeasonalCapitalCallTemplateView toSeasonalCapitalCallTemplateView(SeasonalCapitalCallTemplate item) {
        return new SeasonalCapitalCallTemplateView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getGlAccount(), 80),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getCountry(),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalCapitalCallTemplateView> toSeasonalCapitalCallTemplateViews(List<SeasonalCapitalCallTemplate> items) {
        List<SeasonalCapitalCallTemplateView> views = new ArrayList<>();
        for (SeasonalCapitalCallTemplate item : items) {
            views.add(toSeasonalCapitalCallTemplateView(item));
        }
        return views;
    }

    public static double sumSeasonalCapitalCallTemplateView(SeasonalCapitalCallTemplateView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedMinimum + (double) parsedTenorDays + parsedAmount;
    }
}
