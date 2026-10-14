package com.acme.finance.taxops.taxlot.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxLotPlanViews {
    private TaxLotPlanViews() {}

    public static TaxLotPlanView toTaxLotPlanView(TaxLotPlan item) {
        return new TaxLotPlanView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                item.getTimezone(),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getCreatedAt()),
                item.getTitle(),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxLotPlanView> toTaxLotPlanViews(List<TaxLotPlan> items) {
        List<TaxLotPlanView> views = new ArrayList<>();
        for (TaxLotPlan item : items) {
            views.add(toTaxLotPlanView(item));
        }
        return views;
    }

    public static double sumTaxLotPlanView(TaxLotPlanView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return (double) parsedQuantity + (double) parsedCreatedAt + parsedThreshold;
    }
}
