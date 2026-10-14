package com.acme.finance.regreport.template.policy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingTemplatePolicyViews {
    private RollingTemplatePolicyViews() {}

    public static RollingTemplatePolicyView toRollingTemplatePolicyView(RollingTemplatePolicy item) {
        return new RollingTemplatePolicyView(
                item.getCode(),
                item.getLabel(),
                item.getChannel(),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getWindowDays()),
                item.getCountry(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingTemplatePolicyView> toRollingTemplatePolicyViews(List<RollingTemplatePolicy> items) {
        List<RollingTemplatePolicyView> views = new ArrayList<>();
        for (RollingTemplatePolicy item : items) {
            views.add(toRollingTemplatePolicyView(item));
        }
        return views;
    }

    public static double sumRollingTemplatePolicyView(RollingTemplatePolicyView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedPriority = Integer.parseInt(view.priority());
        return (double) parsedRevision + parsedMinimum + (double) parsedPriority;
    }
}
