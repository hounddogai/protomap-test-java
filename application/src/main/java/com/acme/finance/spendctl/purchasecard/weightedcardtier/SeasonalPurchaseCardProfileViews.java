package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalPurchaseCardProfileViews {
    private SeasonalPurchaseCardProfileViews() {}

    public static SeasonalPurchaseCardProfileView toSeasonalPurchaseCardProfileView(SeasonalPurchaseCardProfile item) {
        return new SeasonalPurchaseCardProfileView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getName(), 40),
                Text.truncate(item.getPhone(), 64),
                Integer.toString(item.getDurationMinutes()),
                item.getReviewer(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalPurchaseCardProfileView> toSeasonalPurchaseCardProfileViews(List<SeasonalPurchaseCardProfile> items) {
        List<SeasonalPurchaseCardProfileView> views = new ArrayList<>();
        for (SeasonalPurchaseCardProfile item : items) {
            views.add(toSeasonalPurchaseCardProfileView(item));
        }
        return views;
    }

    public static double sumSeasonalPurchaseCardProfileView(SeasonalPurchaseCardProfileView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedDurationMinutes;
    }
}
