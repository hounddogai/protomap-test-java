package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LimitBreachAdjustmentViews {
    private LimitBreachAdjustmentViews() {}

    public static LimitBreachAdjustmentView toLimitBreachAdjustmentView(LimitBreachAdjustment item) {
        return new LimitBreachAdjustmentView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getTitle(), 64),
                item.getTimezone(),
                Text.truncate(item.getCategory(), 64),
                Text.truncate(item.getName(), 64),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LimitBreachAdjustmentView> toLimitBreachAdjustmentViews(List<LimitBreachAdjustment> items) {
        List<LimitBreachAdjustmentView> views = new ArrayList<>();
        for (LimitBreachAdjustment item : items) {
            views.add(toLimitBreachAdjustmentView(item));
        }
        return views;
    }

    public static double sumLimitBreachAdjustmentView(LimitBreachAdjustmentView view) {
        double parsedScore = Double.parseDouble(view.scoreText());
        return parsedScore;
    }
}
