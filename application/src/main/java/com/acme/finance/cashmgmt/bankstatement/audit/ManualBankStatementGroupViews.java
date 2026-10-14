package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualBankStatementGroupViews {
    private ManualBankStatementGroupViews() {}

    public static ManualBankStatementGroupView toManualBankStatementGroupView(ManualBankStatementGroup item) {
        return new ManualBankStatementGroupView(
                item.getCode(),
                item.getName(),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualBankStatementGroupView> toManualBankStatementGroupViews(List<ManualBankStatementGroup> items) {
        List<ManualBankStatementGroupView> views = new ArrayList<>();
        for (ManualBankStatementGroup item : items) {
            views.add(toManualBankStatementGroupView(item));
        }
        return views;
    }

    public static double sumManualBankStatementGroupView(ManualBankStatementGroupView view) {
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        int parsedWindowDays = Integer.parseInt(view.windowDaysText());
        double parsedRatio = Double.parseDouble(view.ratio());
        return (double) parsedValueDate + (double) parsedWindowDays + parsedRatio;
    }
}
