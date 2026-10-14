package com.acme.finance.cashmgmt.bankstatement.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BankStatementEntryViews {
    private BankStatementEntryViews() {}

    public static BankStatementEntryView toBankStatementEntryView(BankStatementEntry item) {
        return new BankStatementEntryView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getCurrency(),
                Integer.toString(item.getLimit()),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getVersion()),
                item.getContactEmail(),
                item.getSource(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BankStatementEntryView> toBankStatementEntryViews(List<BankStatementEntry> items) {
        List<BankStatementEntryView> views = new ArrayList<>();
        for (BankStatementEntry item : items) {
            views.add(toBankStatementEntryView(item));
        }
        return views;
    }

    public static double sumBankStatementEntryView(BankStatementEntryView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedMargin = Double.parseDouble(view.margin());
        return parsedFxRate + (double) parsedLimit + parsedMargin;
    }
}
