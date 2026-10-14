package com.acme.finance.taxops.taxlot.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackTaxLotBudgetViews {
    private FallbackTaxLotBudgetViews() {}

    public static FallbackTaxLotBudgetView toFallbackTaxLotBudgetView(FallbackTaxLotBudget item) {
        return new FallbackTaxLotBudgetView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                Text.truncate(item.getDescription(), 40),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackTaxLotBudgetView> toFallbackTaxLotBudgetViews(List<FallbackTaxLotBudget> items) {
        List<FallbackTaxLotBudgetView> views = new ArrayList<>();
        for (FallbackTaxLotBudget item : items) {
            views.add(toFallbackTaxLotBudgetView(item));
        }
        return views;
    }

    public static double sumFallbackTaxLotBudgetView(FallbackTaxLotBudgetView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedRate = Double.parseDouble(view.rate());
        return parsedFxRate + parsedRate;
    }
}
