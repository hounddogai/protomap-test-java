package com.acme.finance.fpna.headcountplan.template;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class HeadcountPlanTemplateViews {
    private HeadcountPlanTemplateViews() {}

    public static HeadcountPlanTemplateView toHeadcountPlanTemplateView(HeadcountPlanTemplate item) {
        return new HeadcountPlanTemplateView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getUpdatedAt()),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<HeadcountPlanTemplateView> toHeadcountPlanTemplateViews(List<HeadcountPlanTemplate> items) {
        List<HeadcountPlanTemplateView> views = new ArrayList<>();
        for (HeadcountPlanTemplate item : items) {
            views.add(toHeadcountPlanTemplateView(item));
        }
        return views;
    }

    public static double sumHeadcountPlanTemplateView(HeadcountPlanTemplateView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedUpdatedAt + parsedTaxRate;
    }
}
