package com.acme.finance.regreport.template.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplatePlanViews {
    private TemplatePlanViews() {}

    public static TemplatePlanView toTemplatePlanView(TemplatePlan item) {
        return new TemplatePlanView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getQuantity()),
                item.getInvoiceRef(),
                item.getCountry(),
                item.getEntityCode(),
                Text.truncate(item.getChecksum(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TemplatePlanView> toTemplatePlanViews(List<TemplatePlan> items) {
        List<TemplatePlanView> views = new ArrayList<>();
        for (TemplatePlan item : items) {
            views.add(toTemplatePlanView(item));
        }
        return views;
    }

    public static double sumTemplatePlanView(TemplatePlanView view) {
        int parsedQuantity = Integer.parseInt(view.quantityText());
        return (double) parsedQuantity;
    }
}
