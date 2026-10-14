package com.acme.finance.revrec.billing.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BillingTemplateViews {
    private BillingTemplateViews() {}

    public static BillingTemplateView toBillingTemplateView(BillingTemplate item) {
        return new BillingTemplateView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                item.getNotes(),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BillingTemplateView> toBillingTemplateViews(List<BillingTemplate> items) {
        List<BillingTemplateView> views = new ArrayList<>();
        for (BillingTemplate item : items) {
            views.add(toBillingTemplateView(item));
        }
        return views;
    }

    public static double sumBillingTemplateView(BillingTemplateView view) {
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        return (double) parsedAttempts;
    }
}
