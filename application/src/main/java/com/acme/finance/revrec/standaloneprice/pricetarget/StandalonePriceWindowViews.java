package com.acme.finance.revrec.standaloneprice.pricetarget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StandalonePriceWindowViews {
    private StandalonePriceWindowViews() {}

    public static StandalonePriceWindowView toStandalonePriceWindowView(StandalonePriceWindow item) {
        return new StandalonePriceWindowView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getCurrency(), 40),
                item.getCostCenter(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Text.truncate(item.getPhone(), 80),
                Text.truncate(item.getDescription(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StandalonePriceWindowView> toStandalonePriceWindowViews(List<StandalonePriceWindow> items) {
        List<StandalonePriceWindowView> views = new ArrayList<>();
        for (StandalonePriceWindow item : items) {
            views.add(toStandalonePriceWindowView(item));
        }
        return views;
    }

    public static double sumStandalonePriceWindowView(StandalonePriceWindowView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return parsedFloorValue + parsedMargin + (double) parsedExpiresAt;
    }
}
