package com.acme.finance.fpna.headcountplan.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class HeadcountPlanAdjustmentViews {
    private HeadcountPlanAdjustmentViews() {}

    public static HeadcountPlanAdjustmentView toHeadcountPlanAdjustmentView(HeadcountPlanAdjustment item) {
        return new HeadcountPlanAdjustmentView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getTitle(), 40),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getName(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<HeadcountPlanAdjustmentView> toHeadcountPlanAdjustmentViews(List<HeadcountPlanAdjustment> items) {
        List<HeadcountPlanAdjustmentView> views = new ArrayList<>();
        for (HeadcountPlanAdjustment item : items) {
            views.add(toHeadcountPlanAdjustmentView(item));
        }
        return views;
    }

    public static double sumHeadcountPlanAdjustmentView(HeadcountPlanAdjustmentView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        double parsedScore = Double.parseDouble(view.scoreText());
        return (double) parsedValueDate + parsedTaxRate + parsedScore;
    }
}
