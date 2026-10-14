package com.acme.finance.revrec.standaloneprice.pricewindow;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictStandalonePriceVarianceViews {
    private StrictStandalonePriceVarianceViews() {}

    public static StrictStandalonePriceVarianceView toStrictStandalonePriceVarianceView(StrictStandalonePriceVariance item) {
        return new StrictStandalonePriceVarianceView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                item.getOwnerId(),
                Text.truncate(item.getNotes(), 40),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictStandalonePriceVarianceView> toStrictStandalonePriceVarianceViews(List<StrictStandalonePriceVariance> items) {
        List<StrictStandalonePriceVarianceView> views = new ArrayList<>();
        for (StrictStandalonePriceVariance item : items) {
            views.add(toStrictStandalonePriceVarianceView(item));
        }
        return views;
    }

    public static double sumStrictStandalonePriceVarianceView(StrictStandalonePriceVarianceView view) {
        double parsedRate = Double.parseDouble(view.rateText());
        return parsedRate;
    }
}
