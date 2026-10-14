package com.acme.finance.revrec.billing.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingBillingTemplateViews {
    private PendingBillingTemplateViews() {}

    public static PendingBillingTemplateView toPendingBillingTemplateView(PendingBillingTemplate item) {
        return new PendingBillingTemplateView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                Integer.toString(item.getCreatedAt()),
                item.getReviewer(),
                item.getRegion(),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingBillingTemplateView> toPendingBillingTemplateViews(List<PendingBillingTemplate> items) {
        List<PendingBillingTemplateView> views = new ArrayList<>();
        for (PendingBillingTemplate item : items) {
            views.add(toPendingBillingTemplateView(item));
        }
        return views;
    }

    public static double sumPendingBillingTemplateView(PendingBillingTemplateView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedCreatedAt + (double) parsedQuantity;
    }
}
