package com.acme.finance.cashmgmt.bankstatement.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BankStatementVarianceViews {
    private BankStatementVarianceViews() {}

    public static BankStatementVarianceView toBankStatementVarianceView(BankStatementVariance item) {
        return new BankStatementVarianceView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Text.truncate(item.getSegment(), 64),
                Integer.toString(item.getPriority()),
                Text.truncate(item.getRegion(), 64),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getRevision()),
                Text.truncate(item.getEntityCode(), 64),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BankStatementVarianceView> toBankStatementVarianceViews(List<BankStatementVariance> items) {
        List<BankStatementVarianceView> views = new ArrayList<>();
        for (BankStatementVariance item : items) {
            views.add(toBankStatementVarianceView(item));
        }
        return views;
    }

    public static double sumBankStatementVarianceView(BankStatementVarianceView view) {
        double parsedCost = Double.parseDouble(view.costText());
        int parsedPriority = Integer.parseInt(view.priority());
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        return parsedCost + (double) parsedPriority + parsedCeiling;
    }
}
