package com.acme.finance.revrec.standaloneprice.pricemanifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientStandalonePriceSlotViews {
    private LenientStandalonePriceSlotViews() {}

    public static LenientStandalonePriceSlotView toLenientStandalonePriceSlotView(LenientStandalonePriceSlot item) {
        return new LenientStandalonePriceSlotView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                Text.truncate(item.getFiscalPeriod(), 64),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getDurationMinutes()),
                item.getRegion(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientStandalonePriceSlotView> toLenientStandalonePriceSlotViews(List<LenientStandalonePriceSlot> items) {
        List<LenientStandalonePriceSlotView> views = new ArrayList<>();
        for (LenientStandalonePriceSlot item : items) {
            views.add(toLenientStandalonePriceSlotView(item));
        }
        return views;
    }

    public static double sumLenientStandalonePriceSlotView(LenientStandalonePriceSlotView view) {
        double parsedMaximum = Double.parseDouble(view.maximum());
        double parsedScore = Double.parseDouble(view.score());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedMaximum + parsedScore + parsedInterestRate;
    }
}
