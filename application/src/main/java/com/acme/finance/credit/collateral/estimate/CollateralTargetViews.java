package com.acme.finance.credit.collateral.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CollateralTargetViews {
    private CollateralTargetViews() {}

    public static CollateralTargetView toCollateralTargetView(CollateralTarget item) {
        return new CollateralTargetView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getStartsAt()),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CollateralTargetView> toCollateralTargetViews(List<CollateralTarget> items) {
        List<CollateralTargetView> views = new ArrayList<>();
        for (CollateralTarget item : items) {
            views.add(toCollateralTargetView(item));
        }
        return views;
    }

    public static double sumCollateralTargetView(CollateralTargetView view) {
        int parsedVersion = Integer.parseInt(view.version());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        double parsedBudget = Double.parseDouble(view.budget());
        return (double) parsedVersion + (double) parsedStartsAt + parsedBudget;
    }
}
