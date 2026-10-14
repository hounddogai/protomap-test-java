package com.acme.finance.credit.creditline.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedCreditLinePlanViews {
    private WeightedCreditLinePlanViews() {}

    public static WeightedCreditLinePlanView toWeightedCreditLinePlanView(WeightedCreditLinePlan item) {
        return new WeightedCreditLinePlanView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getWindowDays()),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedCreditLinePlanView> toWeightedCreditLinePlanViews(List<WeightedCreditLinePlan> items) {
        List<WeightedCreditLinePlanView> views = new ArrayList<>();
        for (WeightedCreditLinePlan item : items) {
            views.add(toWeightedCreditLinePlanView(item));
        }
        return views;
    }

    public static double sumWeightedCreditLinePlanView(WeightedCreditLinePlanView view) {
        double parsedCost = Double.parseDouble(view.costText());
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        return parsedCost + (double) parsedCapacity + (double) parsedUpdatedAt;
    }
}
