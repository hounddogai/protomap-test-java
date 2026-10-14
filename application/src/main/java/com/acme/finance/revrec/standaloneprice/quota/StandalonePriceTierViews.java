package com.acme.finance.revrec.standaloneprice.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StandalonePriceTierViews {
    private StandalonePriceTierViews() {}

    public static StandalonePriceTierView toStandalonePriceTierView(StandalonePriceTier item) {
        return new StandalonePriceTierView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                item.getCountry(),
                item.getNotes(),
                item.getFiscalPeriod(),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getLimit()),
                item.getLocale(),
                item.getCategory(),
                item.getChannel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StandalonePriceTierView> toStandalonePriceTierViews(List<StandalonePriceTier> items) {
        List<StandalonePriceTierView> views = new ArrayList<>();
        for (StandalonePriceTier item : items) {
            views.add(toStandalonePriceTierView(item));
        }
        return views;
    }

    public static double sumStandalonePriceTierView(StandalonePriceTierView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        int parsedLimit = Integer.parseInt(view.limit());
        return (double) parsedQuantity + (double) parsedLimit;
    }
}
