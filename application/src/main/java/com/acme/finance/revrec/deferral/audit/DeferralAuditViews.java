package com.acme.finance.revrec.deferral.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DeferralAuditViews {
    private DeferralAuditViews() {}

    public static DeferralAuditView toDeferralAuditView(DeferralAudit item) {
        return new DeferralAuditView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getLedgerCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DeferralAuditView> toDeferralAuditViews(List<DeferralAudit> items) {
        List<DeferralAuditView> views = new ArrayList<>();
        for (DeferralAudit item : items) {
            views.add(toDeferralAuditView(item));
        }
        return views;
    }

    public static double sumDeferralAuditView(DeferralAuditView view) {
        double parsedBudget = Double.parseDouble(view.budgetText());
        return parsedBudget;
    }
}
