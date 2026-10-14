package com.acme.finance.credit.limitbreach.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalLimitBreachAuditViews {
    private GlobalLimitBreachAuditViews() {}

    public static GlobalLimitBreachAuditView toGlobalLimitBreachAuditView(GlobalLimitBreachAudit item) {
        return new GlobalLimitBreachAuditView(
                item.getCode(),
                item.getName(),
                item.getEntityCode(),
                Text.truncate(item.getCountry(), 64),
                Integer.toString(item.getTenorDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalLimitBreachAuditView> toGlobalLimitBreachAuditViews(List<GlobalLimitBreachAudit> items) {
        List<GlobalLimitBreachAuditView> views = new ArrayList<>();
        for (GlobalLimitBreachAudit item : items) {
            views.add(toGlobalLimitBreachAuditView(item));
        }
        return views;
    }

    public static double sumGlobalLimitBreachAuditView(GlobalLimitBreachAuditView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return (double) parsedTenorDays;
    }
}
