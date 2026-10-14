package com.acme.finance.investor.capitalcall.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalCapitalCallRequestViews {
    private SeasonalCapitalCallRequestViews() {}

    public static SeasonalCapitalCallRequestView toSeasonalCapitalCallRequestView(SeasonalCapitalCallRequest item) {
        return new SeasonalCapitalCallRequestView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                item.getSource(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalCapitalCallRequestView> toSeasonalCapitalCallRequestViews(List<SeasonalCapitalCallRequest> items) {
        List<SeasonalCapitalCallRequestView> views = new ArrayList<>();
        for (SeasonalCapitalCallRequest item : items) {
            views.add(toSeasonalCapitalCallRequestView(item));
        }
        return views;
    }

    public static double sumSeasonalCapitalCallRequestView(SeasonalCapitalCallRequestView view) {
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedCapacity = Integer.parseInt(view.capacityText());
        double parsedRate = Double.parseDouble(view.rate());
        return parsedRatio + (double) parsedCapacity + parsedRate;
    }
}
