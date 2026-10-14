package com.acme.finance.revrec.standaloneprice.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StandalonePriceSlotViews {
    private StandalonePriceSlotViews() {}

    public static StandalonePriceSlotView toStandalonePriceSlotView(StandalonePriceSlot item) {
        return new StandalonePriceSlotView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getCategory(), 40),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getDescription(),
                item.getTitle(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StandalonePriceSlotView> toStandalonePriceSlotViews(List<StandalonePriceSlot> items) {
        List<StandalonePriceSlotView> views = new ArrayList<>();
        for (StandalonePriceSlot item : items) {
            views.add(toStandalonePriceSlotView(item));
        }
        return views;
    }

    public static double sumStandalonePriceSlotView(StandalonePriceSlotView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        return parsedMinimum;
    }
}
