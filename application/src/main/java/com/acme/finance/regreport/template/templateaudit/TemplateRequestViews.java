package com.acme.finance.regreport.template.templateaudit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplateRequestViews {
    private TemplateRequestViews() {}

    public static TemplateRequestView toTemplateRequestView(TemplateRequest item) {
        return new TemplateRequestView(
                item.getCode(),
                item.getName(),
                item.getGlAccount(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getWindowDays()),
                item.getContactEmail(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TemplateRequestView> toTemplateRequestViews(List<TemplateRequest> items) {
        List<TemplateRequestView> views = new ArrayList<>();
        for (TemplateRequest item : items) {
            views.add(toTemplateRequestView(item));
        }
        return views;
    }

    public static double sumTemplateRequestView(TemplateRequestView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedQuantity = Integer.parseInt(view.quantity());
        int parsedWindowDays = Integer.parseInt(view.windowDaysText());
        return parsedInterestRate + (double) parsedQuantity + (double) parsedWindowDays;
    }
}
