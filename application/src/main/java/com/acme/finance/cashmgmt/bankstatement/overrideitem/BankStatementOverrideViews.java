package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BankStatementOverrideViews {
    private BankStatementOverrideViews() {}

    public static BankStatementOverrideView toBankStatementOverrideView(BankStatementOverride item) {
        return new BankStatementOverrideView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getCostCenter(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BankStatementOverrideView> toBankStatementOverrideViews(List<BankStatementOverride> items) {
        List<BankStatementOverrideView> views = new ArrayList<>();
        for (BankStatementOverride item : items) {
            views.add(toBankStatementOverrideView(item));
        }
        return views;
    }

    public static double sumBankStatementOverrideView(BankStatementOverrideView view) {
        double parsedRate = Double.parseDouble(view.rate());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return parsedRate + parsedApprovalLimit;
    }
}
