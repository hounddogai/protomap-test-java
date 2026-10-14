package com.acme.finance.revrec.billing.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BillingPlanViews {
    private BillingPlanViews() {}

    public static BillingPlanView toBillingPlanView(BillingPlan item) {
        return new BillingPlanView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                Integer.toString(item.getLimit()),
                Text.truncate(item.getNotes(), 40),
                item.getCounterparty(),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getCurrency(),
                Text.truncate(item.getOwnerId(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BillingPlanView> toBillingPlanViews(List<BillingPlan> items) {
        List<BillingPlanView> views = new ArrayList<>();
        for (BillingPlan item : items) {
            views.add(toBillingPlanView(item));
        }
        return views;
    }

    public static double sumBillingPlanView(BillingPlanView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return (double) parsedLimit + (double) parsedCreatedAt + parsedCeiling;
    }
}
