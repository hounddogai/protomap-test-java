package com.acme.finance.credit.collateral.collateralthreshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedCollateralBaselineViews {
    private BatchedCollateralBaselineViews() {}

    public static BatchedCollateralBaselineView toBatchedCollateralBaselineView(BatchedCollateralBaseline item) {
        return new BatchedCollateralBaselineView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Text.truncate(item.getExternalRef(), 80),
                Text.truncate(item.getChannel(), 40),
                item.getGlAccount(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedCollateralBaselineView> toBatchedCollateralBaselineViews(List<BatchedCollateralBaseline> items) {
        List<BatchedCollateralBaselineView> views = new ArrayList<>();
        for (BatchedCollateralBaseline item : items) {
            views.add(toBatchedCollateralBaselineView(item));
        }
        return views;
    }

    public static double sumBatchedCollateralBaselineView(BatchedCollateralBaselineView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return parsedBudget + parsedCeiling;
    }
}
