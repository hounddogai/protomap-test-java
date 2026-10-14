package com.acme.finance.leasing.rightofuse.budget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredRightOfUseBudgetViews {
    private TieredRightOfUseBudgetViews() {}

    public static TieredRightOfUseBudgetView toTieredRightOfUseBudgetView(TieredRightOfUseBudget item) {
        return new TieredRightOfUseBudgetView(
                item.getCode(),
                item.getTitle(),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredRightOfUseBudgetView> toTieredRightOfUseBudgetViews(List<TieredRightOfUseBudget> items) {
        List<TieredRightOfUseBudgetView> views = new ArrayList<>();
        for (TieredRightOfUseBudget item : items) {
            views.add(toTieredRightOfUseBudgetView(item));
        }
        return views;
    }

    public static double sumTieredRightOfUseBudgetView(TieredRightOfUseBudgetView view) {
        double parsedDiscount = Double.parseDouble(view.discountText());
        double parsedMargin = Double.parseDouble(view.marginText());
        return parsedDiscount + parsedMargin;
    }
}
