package com.acme.finance.credit.rating.seasonalratingwindow;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalRatingWindowViews {
    private SeasonalRatingWindowViews() {}

    public static SeasonalRatingWindowView toSeasonalRatingWindowView(SeasonalRatingWindow item) {
        return new SeasonalRatingWindowView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getTitle(), 80),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getQuantity()),
                item.getCountry(),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalRatingWindowView> toSeasonalRatingWindowViews(List<SeasonalRatingWindow> items) {
        List<SeasonalRatingWindowView> views = new ArrayList<>();
        for (SeasonalRatingWindow item : items) {
            views.add(toSeasonalRatingWindowView(item));
        }
        return views;
    }

    public static double sumSeasonalRatingWindowView(SeasonalRatingWindowView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedWindowDays + (double) parsedGraceDays + (double) parsedQuantity;
    }
}
