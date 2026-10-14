package com.acme.finance.regreport.statutoryreturn.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalStatutoryReturnRequestViews {
    private SeasonalStatutoryReturnRequestViews() {}

    public static SeasonalStatutoryReturnRequestView toSeasonalStatutoryReturnRequestView(SeasonalStatutoryReturnRequest item) {
        return new SeasonalStatutoryReturnRequestView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getTenorDays()),
                Text.truncate(item.getEntityCode(), 80),
                String.valueOf(item.isActive()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalStatutoryReturnRequestView> toSeasonalStatutoryReturnRequestViews(List<SeasonalStatutoryReturnRequest> items) {
        List<SeasonalStatutoryReturnRequestView> views = new ArrayList<>();
        for (SeasonalStatutoryReturnRequest item : items) {
            views.add(toSeasonalStatutoryReturnRequestView(item));
        }
        return views;
    }

    public static double sumSeasonalStatutoryReturnRequestView(SeasonalStatutoryReturnRequestView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return parsedFloorValue + (double) parsedTenorDays;
    }
}
