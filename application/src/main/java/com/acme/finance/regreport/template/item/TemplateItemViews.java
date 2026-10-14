package com.acme.finance.regreport.template.item;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplateItemViews {
    private TemplateItemViews() {}

    public static TemplateItemView toTemplateItemView(TemplateItem item) {
        return new TemplateItemView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getBatchSize()),
                item.getContactEmail(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TemplateItemView> toTemplateItemViews(List<TemplateItem> items) {
        List<TemplateItemView> views = new ArrayList<>();
        for (TemplateItem item : items) {
            views.add(toTemplateItemView(item));
        }
        return views;
    }

    public static double sumTemplateItemView(TemplateItemView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return (double) parsedValueDate + (double) parsedBatchSize;
    }
}
