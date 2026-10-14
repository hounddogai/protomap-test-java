package com.acme.finance.cashmgmt.bankstatement.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BankStatementMilestoneViews {
    private BankStatementMilestoneViews() {}

    public static BankStatementMilestoneView toBankStatementMilestoneView(BankStatementMilestone item) {
        return new BankStatementMilestoneView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getNotes(),
                Integer.toString(item.getUpdatedAt()),
                item.getLocale(),
                Text.truncate(item.getTimezone(), 120),
                Integer.toString(item.getTenorDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BankStatementMilestoneView> toBankStatementMilestoneViews(List<BankStatementMilestone> items) {
        List<BankStatementMilestoneView> views = new ArrayList<>();
        for (BankStatementMilestone item : items) {
            views.add(toBankStatementMilestoneView(item));
        }
        return views;
    }

    public static double sumBankStatementMilestoneView(BankStatementMilestoneView view) {
        double parsedRate = Double.parseDouble(view.rate());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return parsedRate + (double) parsedUpdatedAt + (double) parsedTenorDays;
    }
}
