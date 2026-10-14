package com.acme.finance.credit.limitbreach.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedLimitBreachTemplateViews {
    private CappedLimitBreachTemplateViews() {}

    public static CappedLimitBreachTemplateView toCappedLimitBreachTemplateView(CappedLimitBreachTemplate item) {
        return new CappedLimitBreachTemplateView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getSource(), 120),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.isPinned()),
                Text.truncate(item.getSummary(), 40),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedLimitBreachTemplateView> toCappedLimitBreachTemplateViews(List<CappedLimitBreachTemplate> items) {
        List<CappedLimitBreachTemplateView> views = new ArrayList<>();
        for (CappedLimitBreachTemplate item : items) {
            views.add(toCappedLimitBreachTemplateView(item));
        }
        return views;
    }

    public static double sumCappedLimitBreachTemplateView(CappedLimitBreachTemplateView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return parsedFxRate + (double) parsedValueDate;
    }
}
