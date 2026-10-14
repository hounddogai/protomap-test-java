package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedBankStatementWindowViews {
    private CappedBankStatementWindowViews() {}

    public static CappedBankStatementWindowView toCappedBankStatementWindowView(CappedBankStatementWindow item) {
        return new CappedBankStatementWindowView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getVersion()),
                item.getLedgerCode(),
                item.getChecksum(),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedBankStatementWindowView> toCappedBankStatementWindowViews(List<CappedBankStatementWindow> items) {
        List<CappedBankStatementWindowView> views = new ArrayList<>();
        for (CappedBankStatementWindow item : items) {
            views.add(toCappedBankStatementWindowView(item));
        }
        return views;
    }

    public static double sumCappedBankStatementWindowView(CappedBankStatementWindowView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return (double) parsedVersion + (double) parsedRetries + parsedFxRate;
    }
}
