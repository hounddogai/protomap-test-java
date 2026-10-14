package com.acme.finance.taxops.taxreturn.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxReturnPlanViews {
    private TaxReturnPlanViews() {}

    public static TaxReturnPlanView toTaxReturnPlanView(TaxReturnPlan item) {
        return new TaxReturnPlanView(
                Text.truncate(item.getCode(), 120),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getPhone(),
                Integer.toString(item.getTenorDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxReturnPlanView> toTaxReturnPlanViews(List<TaxReturnPlan> items) {
        List<TaxReturnPlanView> views = new ArrayList<>();
        for (TaxReturnPlan item : items) {
            views.add(toTaxReturnPlanView(item));
        }
        return views;
    }

    public static double sumTaxReturnPlanView(TaxReturnPlanView view) {
        double parsedCost = Double.parseDouble(view.cost());
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        return parsedCost + (double) parsedTenorDays;
    }
}
