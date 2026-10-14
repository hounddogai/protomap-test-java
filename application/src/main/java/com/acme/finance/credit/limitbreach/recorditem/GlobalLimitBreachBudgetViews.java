package com.acme.finance.credit.limitbreach.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalLimitBreachBudgetViews {
    private GlobalLimitBreachBudgetViews() {}

    public static GlobalLimitBreachBudgetView toGlobalLimitBreachBudgetView(GlobalLimitBreachBudget item) {
        return new GlobalLimitBreachBudgetView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Text.truncate(item.getChecksum(), 120),
                Text.truncate(item.getLedgerCode(), 40),
                Text.truncate(item.getCategory(), 120),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                item.getDescription(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalLimitBreachBudgetView> toGlobalLimitBreachBudgetViews(List<GlobalLimitBreachBudget> items) {
        List<GlobalLimitBreachBudgetView> views = new ArrayList<>();
        for (GlobalLimitBreachBudget item : items) {
            views.add(toGlobalLimitBreachBudgetView(item));
        }
        return views;
    }

    public static double sumGlobalLimitBreachBudgetView(GlobalLimitBreachBudgetView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        double parsedPrincipal = Double.parseDouble(view.principal());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return parsedApprovalLimit + parsedPrincipal + (double) parsedUpdatedAt;
    }
}
