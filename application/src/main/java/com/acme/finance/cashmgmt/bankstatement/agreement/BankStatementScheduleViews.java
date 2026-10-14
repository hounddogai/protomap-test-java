package com.acme.finance.cashmgmt.bankstatement.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BankStatementScheduleViews {
    private BankStatementScheduleViews() {}

    public static BankStatementScheduleView toBankStatementScheduleView(BankStatementSchedule item) {
        return new BankStatementScheduleView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getOwnerId(),
                Text.truncate(item.getReviewer(), 80),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BankStatementScheduleView> toBankStatementScheduleViews(List<BankStatementSchedule> items) {
        List<BankStatementScheduleView> views = new ArrayList<>();
        for (BankStatementSchedule item : items) {
            views.add(toBankStatementScheduleView(item));
        }
        return views;
    }

    public static double sumBankStatementScheduleView(BankStatementScheduleView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedVersion = Integer.parseInt(view.version());
        return parsedTaxRate + (double) parsedCapacity + (double) parsedVersion;
    }
}
