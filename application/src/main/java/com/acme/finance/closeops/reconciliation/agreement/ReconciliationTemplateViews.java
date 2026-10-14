package com.acme.finance.closeops.reconciliation.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReconciliationTemplateViews {
    private ReconciliationTemplateViews() {}

    public static ReconciliationTemplateView toReconciliationTemplateView(ReconciliationTemplate item) {
        return new ReconciliationTemplateView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getCounterparty(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReconciliationTemplateView> toReconciliationTemplateViews(List<ReconciliationTemplate> items) {
        List<ReconciliationTemplateView> views = new ArrayList<>();
        for (ReconciliationTemplate item : items) {
            views.add(toReconciliationTemplateView(item));
        }
        return views;
    }

    public static double sumReconciliationTemplateView(ReconciliationTemplateView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        double parsedBudget = Double.parseDouble(view.budget());
        return parsedInterestRate + parsedBudget;
    }
}
