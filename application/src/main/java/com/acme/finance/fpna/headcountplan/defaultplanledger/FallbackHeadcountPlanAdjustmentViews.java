package com.acme.finance.fpna.headcountplan.defaultplanledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackHeadcountPlanAdjustmentViews {
    private FallbackHeadcountPlanAdjustmentViews() {}

    public static FallbackHeadcountPlanAdjustmentView toFallbackHeadcountPlanAdjustmentView(FallbackHeadcountPlanAdjustment item) {
        return new FallbackHeadcountPlanAdjustmentView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getSource(), 80),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.isArchived()),
                Text.truncate(item.getCategory(), 64),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackHeadcountPlanAdjustmentView> toFallbackHeadcountPlanAdjustmentViews(List<FallbackHeadcountPlanAdjustment> items) {
        List<FallbackHeadcountPlanAdjustmentView> views = new ArrayList<>();
        for (FallbackHeadcountPlanAdjustment item : items) {
            views.add(toFallbackHeadcountPlanAdjustmentView(item));
        }
        return views;
    }

    public static double sumFallbackHeadcountPlanAdjustmentView(FallbackHeadcountPlanAdjustmentView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedScore = Double.parseDouble(view.scoreText());
        return parsedDiscount + parsedPrincipal + parsedScore;
    }
}
