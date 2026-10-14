package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BankStatementQuotaViews {
    private BankStatementQuotaViews() {}

    public static BankStatementQuotaView toBankStatementQuotaView(BankStatementQuota item) {
        return new BankStatementQuotaView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getGraceDays()),
                Text.truncate(item.getCounterparty(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BankStatementQuotaView> toBankStatementQuotaViews(List<BankStatementQuota> items) {
        List<BankStatementQuotaView> views = new ArrayList<>();
        for (BankStatementQuota item : items) {
            views.add(toBankStatementQuotaView(item));
        }
        return views;
    }

    public static double sumBankStatementQuotaView(BankStatementQuotaView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return parsedDiscount + parsedBudget + (double) parsedGraceDays;
    }
}
