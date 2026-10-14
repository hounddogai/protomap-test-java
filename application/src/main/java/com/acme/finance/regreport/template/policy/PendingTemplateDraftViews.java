package com.acme.finance.regreport.template.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingTemplateDraftViews {
    private PendingTemplateDraftViews() {}

    public static PendingTemplateDraftView toPendingTemplateDraftView(PendingTemplateDraft item) {
        return new PendingTemplateDraftView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getChannel(), 40),
                item.getSummary(),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingTemplateDraftView> toPendingTemplateDraftViews(List<PendingTemplateDraft> items) {
        List<PendingTemplateDraftView> views = new ArrayList<>();
        for (PendingTemplateDraft item : items) {
            views.add(toPendingTemplateDraftView(item));
        }
        return views;
    }

    public static double sumPendingTemplateDraftView(PendingTemplateDraftView view) {
        double parsedCost = Double.parseDouble(view.costText());
        return parsedCost;
    }
}
