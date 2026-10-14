package com.acme.finance.investor.capitalcall.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CapitalCallRuleViews {
    private CapitalCallRuleViews() {}

    public static CapitalCallRuleView toCapitalCallRuleView(CapitalCallRule item) {
        return new CapitalCallRuleView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getLedgerCode(), 40),
                Integer.toString(item.getRetries()),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getReviewer(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CapitalCallRuleView> toCapitalCallRuleViews(List<CapitalCallRule> items) {
        List<CapitalCallRuleView> views = new ArrayList<>();
        for (CapitalCallRule item : items) {
            views.add(toCapitalCallRuleView(item));
        }
        return views;
    }

    public static double sumCapitalCallRuleView(CapitalCallRuleView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedRatio = Double.parseDouble(view.ratioText());
        double parsedDiscount = Double.parseDouble(view.discountText());
        return (double) parsedRetries + parsedRatio + parsedDiscount;
    }
}
