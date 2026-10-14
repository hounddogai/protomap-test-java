package com.acme.finance.regreport.statutoryreturn.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnPlanViews {
    private StatutoryReturnPlanViews() {}

    public static StatutoryReturnPlanView toStatutoryReturnPlanView(StatutoryReturnPlan item) {
        return new StatutoryReturnPlanView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getUpdatedAt()),
                Text.truncate(item.getCounterparty(), 80),
                Text.truncate(item.getInvoiceRef(), 120),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Text.truncate(item.getTitle(), 80),
                item.getRegion(),
                item.getLedgerCode(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StatutoryReturnPlanView> toStatutoryReturnPlanViews(List<StatutoryReturnPlan> items) {
        List<StatutoryReturnPlanView> views = new ArrayList<>();
        for (StatutoryReturnPlan item : items) {
            views.add(toStatutoryReturnPlanView(item));
        }
        return views;
    }

    public static double sumStatutoryReturnPlanView(StatutoryReturnPlanView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedCost = Double.parseDouble(view.cost());
        return (double) parsedUpdatedAt + parsedExposure + parsedCost;
    }
}
