package com.acme.finance.taxops.nexus.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalNexusRequestViews {
    private SeasonalNexusRequestViews() {}

    public static SeasonalNexusRequestView toSeasonalNexusRequestView(SeasonalNexusRequest item) {
        return new SeasonalNexusRequestView(
                item.getCode(),
                item.getTitle(),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.isApproved()),
                String.valueOf(item.isActive()),
                Integer.toString(item.getQuantity()),
                Text.truncate(item.getCountry(), 64),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalNexusRequestView> toSeasonalNexusRequestViews(List<SeasonalNexusRequest> items) {
        List<SeasonalNexusRequestView> views = new ArrayList<>();
        for (SeasonalNexusRequest item : items) {
            views.add(toSeasonalNexusRequestView(item));
        }
        return views;
    }

    public static double sumSeasonalNexusRequestView(SeasonalNexusRequestView view) {
        double parsedExposure = Double.parseDouble(view.exposureText());
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedMargin = Double.parseDouble(view.marginText());
        return parsedExposure + (double) parsedQuantity + parsedMargin;
    }
}
