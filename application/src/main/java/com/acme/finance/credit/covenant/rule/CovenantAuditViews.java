package com.acme.finance.credit.covenant.rule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CovenantAuditViews {
    private CovenantAuditViews() {}

    public static CovenantAuditView toCovenantAuditView(CovenantAudit item) {
        return new CovenantAuditView(
                item.getCode(),
                item.getName(),
                item.getTitle(),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CovenantAuditView> toCovenantAuditViews(List<CovenantAudit> items) {
        List<CovenantAuditView> views = new ArrayList<>();
        for (CovenantAudit item : items) {
            views.add(toCovenantAuditView(item));
        }
        return views;
    }

    public static double sumCovenantAuditView(CovenantAuditView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedAmount = Double.parseDouble(view.amountText());
        return (double) parsedUpdatedAt + (double) parsedCreatedAt + parsedAmount;
    }
}
