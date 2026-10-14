package com.acme.finance.taxops.taxreturn.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxReturnSegmentViews {
    private TaxReturnSegmentViews() {}

    public static TaxReturnSegmentView toTaxReturnSegmentView(TaxReturnSegment item) {
        return new TaxReturnSegmentView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                Text.truncate(item.getEntityCode(), 80),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getExternalRef(),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxReturnSegmentView> toTaxReturnSegmentViews(List<TaxReturnSegment> items) {
        List<TaxReturnSegmentView> views = new ArrayList<>();
        for (TaxReturnSegment item : items) {
            views.add(toTaxReturnSegmentView(item));
        }
        return views;
    }

    public static double sumTaxReturnSegmentView(TaxReturnSegmentView view) {
        double parsedCost = Double.parseDouble(view.cost());
        double parsedBudget = Double.parseDouble(view.budget());
        return parsedCost + parsedBudget;
    }
}
