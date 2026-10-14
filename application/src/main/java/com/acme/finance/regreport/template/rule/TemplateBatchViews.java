package com.acme.finance.regreport.template.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplateBatchViews {
    private TemplateBatchViews() {}

    public static TemplateBatchView toTemplateBatchView(TemplateBatch item) {
        return new TemplateBatchView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                item.getUnit(),
                item.getCountry(),
                Text.truncate(item.getSegment(), 80),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TemplateBatchView> toTemplateBatchViews(List<TemplateBatch> items) {
        List<TemplateBatchView> views = new ArrayList<>();
        for (TemplateBatch item : items) {
            views.add(toTemplateBatchView(item));
        }
        return views;
    }

    public static double sumTemplateBatchView(TemplateBatchView view) {
        int parsedQuantity = Integer.parseInt(view.quantityText());
        return (double) parsedQuantity;
    }
}
