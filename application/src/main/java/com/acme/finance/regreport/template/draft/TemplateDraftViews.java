package com.acme.finance.regreport.template.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplateDraftViews {
    private TemplateDraftViews() {}

    public static TemplateDraftView toTemplateDraftView(TemplateDraft item) {
        return new TemplateDraftView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                item.getChannel(),
                item.getFiscalPeriod(),
                Integer.toString(item.getBatchSize()),
                Text.truncate(item.getNotes(), 40),
                item.getTimezone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TemplateDraftView> toTemplateDraftViews(List<TemplateDraft> items) {
        List<TemplateDraftView> views = new ArrayList<>();
        for (TemplateDraft item : items) {
            views.add(toTemplateDraftView(item));
        }
        return views;
    }

    public static double sumTemplateDraftView(TemplateDraftView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return parsedDiscount + (double) parsedBatchSize;
    }
}
