package com.acme.finance.credit.limitbreach.milestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LimitBreachExceptionViews {
    private LimitBreachExceptionViews() {}

    public static LimitBreachExceptionView toLimitBreachExceptionView(LimitBreachException item) {
        return new LimitBreachExceptionView(
                item.getCode(),
                item.getName(),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getContactEmail(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LimitBreachExceptionView> toLimitBreachExceptionViews(List<LimitBreachException> items) {
        List<LimitBreachExceptionView> views = new ArrayList<>();
        for (LimitBreachException item : items) {
            views.add(toLimitBreachExceptionView(item));
        }
        return views;
    }

    public static double sumLimitBreachExceptionView(LimitBreachExceptionView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return parsedApprovalLimit;
    }
}
