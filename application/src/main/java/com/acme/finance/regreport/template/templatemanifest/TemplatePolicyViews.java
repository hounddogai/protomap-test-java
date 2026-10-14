package com.acme.finance.regreport.template.templatemanifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplatePolicyViews {
    private TemplatePolicyViews() {}

    public static TemplatePolicyView toTemplatePolicyView(TemplatePolicy item) {
        return new TemplatePolicyView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                item.getOwnerId(),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getSource(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TemplatePolicyView> toTemplatePolicyViews(List<TemplatePolicy> items) {
        List<TemplatePolicyView> views = new ArrayList<>();
        for (TemplatePolicy item : items) {
            views.add(toTemplatePolicyView(item));
        }
        return views;
    }

    public static double sumTemplatePolicyView(TemplatePolicyView view) {
        double parsedCost = Double.parseDouble(view.cost());
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedCost + parsedBudget + parsedAmount;
    }
}
