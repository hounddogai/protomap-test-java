package com.acme.finance.taxops.withholding.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictWithholdingAdjustmentViews {
    private StrictWithholdingAdjustmentViews() {}

    public static StrictWithholdingAdjustmentView toStrictWithholdingAdjustmentView(StrictWithholdingAdjustment item) {
        return new StrictWithholdingAdjustmentView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getLedgerCode(),
                Text.truncate(item.getDescription(), 40),
                item.getName(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictWithholdingAdjustmentView> toStrictWithholdingAdjustmentViews(List<StrictWithholdingAdjustment> items) {
        List<StrictWithholdingAdjustmentView> views = new ArrayList<>();
        for (StrictWithholdingAdjustment item : items) {
            views.add(toStrictWithholdingAdjustmentView(item));
        }
        return views;
    }

    public static double sumStrictWithholdingAdjustmentView(StrictWithholdingAdjustmentView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedScore = Double.parseDouble(view.scoreText());
        return parsedAmount + parsedScore;
    }
}
