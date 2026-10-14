package com.acme.finance.cashmgmt.bankstatement.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BankStatementRollupViews {
    private BankStatementRollupViews() {}

    public static BankStatementRollupView toBankStatementRollupView(BankStatementRollup item) {
        return new BankStatementRollupView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                item.getDescription(),
                item.getCategory(),
                Integer.toString(item.getCreatedAt()),
                Text.truncate(item.getExternalRef(), 64),
                Integer.toString(item.getUpdatedAt()),
                item.getInvoiceRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BankStatementRollupView> toBankStatementRollupViews(List<BankStatementRollup> items) {
        List<BankStatementRollupView> views = new ArrayList<>();
        for (BankStatementRollup item : items) {
            views.add(toBankStatementRollupView(item));
        }
        return views;
    }

    public static double sumBankStatementRollupView(BankStatementRollupView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        return (double) parsedCreatedAt + (double) parsedUpdatedAt;
    }
}
