package com.acme.finance.investor.allocation.allocationvariance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryAllocationVarianceViews {
    private PrimaryAllocationVarianceViews() {}

    public static PrimaryAllocationVarianceView toPrimaryAllocationVarianceView(PrimaryAllocationVariance item) {
        return new PrimaryAllocationVarianceView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getLabel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryAllocationVarianceView> toPrimaryAllocationVarianceViews(List<PrimaryAllocationVariance> items) {
        List<PrimaryAllocationVarianceView> views = new ArrayList<>();
        for (PrimaryAllocationVariance item : items) {
            views.add(toPrimaryAllocationVarianceView(item));
        }
        return views;
    }

    public static double sumPrimaryAllocationVarianceView(PrimaryAllocationVarianceView view) {
        double parsedRate = Double.parseDouble(view.rate());
        double parsedBudget = Double.parseDouble(view.budgetText());
        return parsedRate + parsedBudget;
    }
}
