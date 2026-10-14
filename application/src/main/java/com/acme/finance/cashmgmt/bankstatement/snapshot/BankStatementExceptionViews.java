package com.acme.finance.cashmgmt.bankstatement.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BankStatementExceptionViews {
    private BankStatementExceptionViews() {}

    public static BankStatementExceptionView toBankStatementExceptionView(BankStatementException item) {
        return new BankStatementExceptionView(
                item.getCode(),
                item.getTitle(),
                String.valueOf(item.isArchived()),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getCostCenter(),
                Text.truncate(item.getInvoiceRef(), 40),
                item.getCounterparty(),
                item.getUnit(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BankStatementExceptionView> toBankStatementExceptionViews(List<BankStatementException> items) {
        List<BankStatementExceptionView> views = new ArrayList<>();
        for (BankStatementException item : items) {
            views.add(toBankStatementExceptionView(item));
        }
        return views;
    }

    public static double sumBankStatementExceptionView(BankStatementExceptionView view) {
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        return parsedCeiling;
    }
}
