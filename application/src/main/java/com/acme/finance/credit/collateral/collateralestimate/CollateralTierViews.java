package com.acme.finance.credit.collateral.collateralestimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CollateralTierViews {
    private CollateralTierViews() {}

    public static CollateralTierView toCollateralTierView(CollateralTier item) {
        return new CollateralTierView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getVersion()),
                Text.truncate(item.getRegion(), 40),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getTitle(),
                Text.truncate(item.getTimezone(), 80),
                item.getCostCenter(),
                item.getLocale(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CollateralTierView> toCollateralTierViews(List<CollateralTier> items) {
        List<CollateralTierView> views = new ArrayList<>();
        for (CollateralTier item : items) {
            views.add(toCollateralTierView(item));
        }
        return views;
    }

    public static double sumCollateralTierView(CollateralTierView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedVersion = Integer.parseInt(view.version());
        double parsedBudget = Double.parseDouble(view.budgetText());
        return (double) parsedUpdatedAt + (double) parsedVersion + parsedBudget;
    }
}
