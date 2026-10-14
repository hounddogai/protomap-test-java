package com.acme.finance.cashmgmt.bankstatement.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BankStatementTargetViews {
    private BankStatementTargetViews() {}

    public static BankStatementTargetView toBankStatementTargetView(BankStatementTarget item) {
        return new BankStatementTargetView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getName(), 120),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Text.truncate(item.getCountry(), 40),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getFiscalPeriod(),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BankStatementTargetView> toBankStatementTargetViews(List<BankStatementTarget> items) {
        List<BankStatementTargetView> views = new ArrayList<>();
        for (BankStatementTarget item : items) {
            views.add(toBankStatementTargetView(item));
        }
        return views;
    }

    public static double sumBankStatementTargetView(BankStatementTargetView view) {
        double parsedScore = Double.parseDouble(view.score());
        double parsedCost = Double.parseDouble(view.costText());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return parsedScore + parsedCost + (double) parsedTenorDays;
    }
}
