package com.acme.finance.cashmgmt.bankstatement.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalBankStatementEntryViews {
    private RegionalBankStatementEntryViews() {}

    public static RegionalBankStatementEntryView toRegionalBankStatementEntryView(RegionalBankStatementEntry item) {
        return new RegionalBankStatementEntryView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getLimit()),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalBankStatementEntryView> toRegionalBankStatementEntryViews(List<RegionalBankStatementEntry> items) {
        List<RegionalBankStatementEntryView> views = new ArrayList<>();
        for (RegionalBankStatementEntry item : items) {
            views.add(toRegionalBankStatementEntryView(item));
        }
        return views;
    }

    public static double sumRegionalBankStatementEntryView(RegionalBankStatementEntryView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedLimit = Integer.parseInt(view.limitText());
        return (double) parsedDurationMinutes + (double) parsedGraceDays + (double) parsedLimit;
    }
}
