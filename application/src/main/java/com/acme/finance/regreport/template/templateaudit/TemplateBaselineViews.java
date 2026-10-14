package com.acme.finance.regreport.template.templateaudit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplateBaselineViews {
    private TemplateBaselineViews() {}

    public static TemplateBaselineView toTemplateBaselineView(TemplateBaseline item) {
        return new TemplateBaselineView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getRegion(),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TemplateBaselineView> toTemplateBaselineViews(List<TemplateBaseline> items) {
        List<TemplateBaselineView> views = new ArrayList<>();
        for (TemplateBaseline item : items) {
            views.add(toTemplateBaselineView(item));
        }
        return views;
    }

    public static double sumTemplateBaselineView(TemplateBaselineView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        double parsedExposure = Double.parseDouble(view.exposureText());
        return parsedInterestRate + (double) parsedCreatedAt + parsedExposure;
    }
}
