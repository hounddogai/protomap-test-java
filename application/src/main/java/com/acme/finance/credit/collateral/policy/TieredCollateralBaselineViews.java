package com.acme.finance.credit.collateral.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredCollateralBaselineViews {
    private TieredCollateralBaselineViews() {}

    public static TieredCollateralBaselineView toTieredCollateralBaselineView(TieredCollateralBaseline item) {
        return new TieredCollateralBaselineView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                Text.truncate(item.getOwnerId(), 64),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Text.truncate(item.getGlAccount(), 64),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getChannel(),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredCollateralBaselineView> toTieredCollateralBaselineViews(List<TieredCollateralBaseline> items) {
        List<TieredCollateralBaselineView> views = new ArrayList<>();
        for (TieredCollateralBaseline item : items) {
            views.add(toTieredCollateralBaselineView(item));
        }
        return views;
    }

    public static double sumTieredCollateralBaselineView(TieredCollateralBaselineView view) {
        double parsedAmount = Double.parseDouble(view.amountText());
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return parsedAmount + parsedMargin + (double) parsedCapacity;
    }
}
