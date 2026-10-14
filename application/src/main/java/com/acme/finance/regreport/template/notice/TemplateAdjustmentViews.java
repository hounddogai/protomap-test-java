package com.acme.finance.regreport.template.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplateAdjustmentViews {
    private TemplateAdjustmentViews() {}

    public static TemplateAdjustmentView toTemplateAdjustmentView(TemplateAdjustment item) {
        return new TemplateAdjustmentView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                Text.truncate(item.getFiscalPeriod(), 40),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TemplateAdjustmentView> toTemplateAdjustmentViews(List<TemplateAdjustment> items) {
        List<TemplateAdjustmentView> views = new ArrayList<>();
        for (TemplateAdjustment item : items) {
            views.add(toTemplateAdjustmentView(item));
        }
        return views;
    }

    public static double sumTemplateAdjustmentView(TemplateAdjustmentView view) {
        double parsedMargin = Double.parseDouble(view.marginText());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return parsedMargin + parsedTaxRate;
    }
}
