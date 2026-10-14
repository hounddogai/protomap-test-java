package com.acme.finance.regreport.template.plan;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplateRecordViews {
    private TemplateRecordViews() {}

    public static TemplateRecordView toTemplateRecordView(TemplateRecord item) {
        return new TemplateRecordView(
                item.getCode(),
                item.getName(),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TemplateRecordView> toTemplateRecordViews(List<TemplateRecord> items) {
        List<TemplateRecordView> views = new ArrayList<>();
        for (TemplateRecord item : items) {
            views.add(toTemplateRecordView(item));
        }
        return views;
    }

    public static double sumTemplateRecordView(TemplateRecordView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        return parsedMargin;
    }
}
