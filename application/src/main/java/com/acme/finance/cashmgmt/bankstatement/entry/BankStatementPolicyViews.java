package com.acme.finance.cashmgmt.bankstatement.entry;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BankStatementPolicyViews {
    private BankStatementPolicyViews() {}

    public static BankStatementPolicyView toBankStatementPolicyView(BankStatementPolicy item) {
        return new BankStatementPolicyView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getCounterparty(),
                item.getInvoiceRef(),
                Integer.toString(item.getRetries()),
                String.valueOf(item.isArchived()),
                item.getSegment(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BankStatementPolicyView> toBankStatementPolicyViews(List<BankStatementPolicy> items) {
        List<BankStatementPolicyView> views = new ArrayList<>();
        for (BankStatementPolicy item : items) {
            views.add(toBankStatementPolicyView(item));
        }
        return views;
    }

    public static double sumBankStatementPolicyView(BankStatementPolicyView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        double parsedPrincipal = Double.parseDouble(view.principal());
        int parsedRetries = Integer.parseInt(view.retriesText());
        return parsedTaxRate + parsedPrincipal + (double) parsedRetries;
    }
}
