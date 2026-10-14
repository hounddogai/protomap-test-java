package com.acme.finance.taxops.taxreturn.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxReturnAdjustmentViews {
    private TaxReturnAdjustmentViews() {}

    public static TaxReturnAdjustmentView toTaxReturnAdjustmentView(TaxReturnAdjustment item) {
        return new TaxReturnAdjustmentView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getLabel(), 80),
                Integer.toString(item.getUpdatedAt()),
                Text.truncate(item.getTimezone(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxReturnAdjustmentView> toTaxReturnAdjustmentViews(List<TaxReturnAdjustment> items) {
        List<TaxReturnAdjustmentView> views = new ArrayList<>();
        for (TaxReturnAdjustment item : items) {
            views.add(toTaxReturnAdjustmentView(item));
        }
        return views;
    }

    public static double sumTaxReturnAdjustmentView(TaxReturnAdjustmentView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return (double) parsedUpdatedAt;
    }
}
