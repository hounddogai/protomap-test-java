package com.acme.finance.regreport.template.templateaudit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplateSlotViews {
    private TemplateSlotViews() {}

    public static TemplateSlotView toTemplateSlotView(TemplateSlot item) {
        return new TemplateSlotView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                Integer.toString(item.getUpdatedAt()),
                item.getName(),
                item.getInvoiceRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TemplateSlotView> toTemplateSlotViews(List<TemplateSlot> items) {
        List<TemplateSlotView> views = new ArrayList<>();
        for (TemplateSlot item : items) {
            views.add(toTemplateSlotView(item));
        }
        return views;
    }

    public static double sumTemplateSlotView(TemplateSlotView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        return (double) parsedUpdatedAt;
    }
}
