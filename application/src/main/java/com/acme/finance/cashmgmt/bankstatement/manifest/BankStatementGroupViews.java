package com.acme.finance.cashmgmt.bankstatement.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BankStatementGroupViews {
    private BankStatementGroupViews() {}

    public static BankStatementGroupView toBankStatementGroupView(BankStatementGroup item) {
        return new BankStatementGroupView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                Text.truncate(item.getSource(), 120),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BankStatementGroupView> toBankStatementGroupViews(List<BankStatementGroup> items) {
        List<BankStatementGroupView> views = new ArrayList<>();
        for (BankStatementGroup item : items) {
            views.add(toBankStatementGroupView(item));
        }
        return views;
    }

    public static double sumBankStatementGroupView(BankStatementGroupView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedCost = Double.parseDouble(view.costText());
        return parsedExposure + (double) parsedRevision + parsedCost;
    }
}
