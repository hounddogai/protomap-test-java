package com.acme.finance.fpna.variance.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VarianceAdjustmentViews {
    private VarianceAdjustmentViews() {}

    public static VarianceAdjustmentView toVarianceAdjustmentView(VarianceAdjustment item) {
        return new VarianceAdjustmentView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getContactEmail(),
                Text.truncate(item.getCountry(), 120),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VarianceAdjustmentView> toVarianceAdjustmentViews(List<VarianceAdjustment> items) {
        List<VarianceAdjustmentView> views = new ArrayList<>();
        for (VarianceAdjustment item : items) {
            views.add(toVarianceAdjustmentView(item));
        }
        return views;
    }

    public static double sumVarianceAdjustmentView(VarianceAdjustmentView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedDiscount + parsedWeight + parsedAmount;
    }
}
