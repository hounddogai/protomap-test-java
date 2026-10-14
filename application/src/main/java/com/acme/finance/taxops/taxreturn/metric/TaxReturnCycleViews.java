package com.acme.finance.taxops.taxreturn.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxReturnCycleViews {
    private TaxReturnCycleViews() {}

    public static TaxReturnCycleView toTaxReturnCycleView(TaxReturnCycle item) {
        return new TaxReturnCycleView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Text.truncate(item.getLabel(), 64),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxReturnCycleView> toTaxReturnCycleViews(List<TaxReturnCycle> items) {
        List<TaxReturnCycleView> views = new ArrayList<>();
        for (TaxReturnCycle item : items) {
            views.add(toTaxReturnCycleView(item));
        }
        return views;
    }

    public static double sumTaxReturnCycleView(TaxReturnCycleView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        double parsedBudget = Double.parseDouble(view.budget());
        return parsedFloorValue + parsedBudget;
    }
}
