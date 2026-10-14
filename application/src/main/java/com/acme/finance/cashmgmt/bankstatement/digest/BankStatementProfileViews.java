package com.acme.finance.cashmgmt.bankstatement.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BankStatementProfileViews {
    private BankStatementProfileViews() {}

    public static BankStatementProfileView toBankStatementProfileView(BankStatementProfile item) {
        return new BankStatementProfileView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                Integer.toString(item.getBatchSize()),
                item.getPhone(),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BankStatementProfileView> toBankStatementProfileViews(List<BankStatementProfile> items) {
        List<BankStatementProfileView> views = new ArrayList<>();
        for (BankStatementProfile item : items) {
            views.add(toBankStatementProfileView(item));
        }
        return views;
    }

    public static double sumBankStatementProfileView(BankStatementProfileView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        double parsedDiscount = Double.parseDouble(view.discountText());
        return (double) parsedBatchSize + (double) parsedStartsAt + parsedDiscount;
    }
}
