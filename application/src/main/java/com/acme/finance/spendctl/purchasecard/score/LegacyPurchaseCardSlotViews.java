package com.acme.finance.spendctl.purchasecard.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyPurchaseCardSlotViews {
    private LegacyPurchaseCardSlotViews() {}

    public static LegacyPurchaseCardSlotView toLegacyPurchaseCardSlotView(LegacyPurchaseCardSlot item) {
        return new LegacyPurchaseCardSlotView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getSegment(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyPurchaseCardSlotView> toLegacyPurchaseCardSlotViews(List<LegacyPurchaseCardSlot> items) {
        List<LegacyPurchaseCardSlotView> views = new ArrayList<>();
        for (LegacyPurchaseCardSlot item : items) {
            views.add(toLegacyPurchaseCardSlotView(item));
        }
        return views;
    }

    public static double sumLegacyPurchaseCardSlotView(LegacyPurchaseCardSlotView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        return parsedMargin;
    }
}
