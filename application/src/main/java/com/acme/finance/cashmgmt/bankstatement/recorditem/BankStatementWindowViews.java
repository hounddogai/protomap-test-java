package com.acme.finance.cashmgmt.bankstatement.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BankStatementWindowViews {
    private BankStatementWindowViews() {}

    public static BankStatementWindowView toBankStatementWindowView(BankStatementWindow item) {
        return new BankStatementWindowView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                item.getInvoiceRef(),
                item.getReviewer(),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BankStatementWindowView> toBankStatementWindowViews(List<BankStatementWindow> items) {
        List<BankStatementWindowView> views = new ArrayList<>();
        for (BankStatementWindow item : items) {
            views.add(toBankStatementWindowView(item));
        }
        return views;
    }

    public static double sumBankStatementWindowView(BankStatementWindowView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return parsedApprovalLimit;
    }
}
