package com.acme.finance.spendctl.purchasecard.cardscore;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedPurchaseCardAllocationViews {
    private WeightedPurchaseCardAllocationViews() {}

    public static WeightedPurchaseCardAllocationView toWeightedPurchaseCardAllocationView(WeightedPurchaseCardAllocation item) {
        return new WeightedPurchaseCardAllocationView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                Text.truncate(item.getOwnerId(), 120),
                String.valueOf(item.isArchived()),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedPurchaseCardAllocationView> toWeightedPurchaseCardAllocationViews(List<WeightedPurchaseCardAllocation> items) {
        List<WeightedPurchaseCardAllocationView> views = new ArrayList<>();
        for (WeightedPurchaseCardAllocation item : items) {
            views.add(toWeightedPurchaseCardAllocationView(item));
        }
        return views;
    }

    public static double sumWeightedPurchaseCardAllocationView(WeightedPurchaseCardAllocationView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        return parsedMargin;
    }
}
