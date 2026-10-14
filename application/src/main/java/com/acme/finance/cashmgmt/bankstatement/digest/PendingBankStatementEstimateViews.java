package com.acme.finance.cashmgmt.bankstatement.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingBankStatementEstimateViews {
    private PendingBankStatementEstimateViews() {}

    public static PendingBankStatementEstimateView toPendingBankStatementEstimateView(PendingBankStatementEstimate item) {
        return new PendingBankStatementEstimateView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                Integer.toString(item.getTenorDays()),
                Text.truncate(item.getChannel(), 64),
                item.getNotes(),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingBankStatementEstimateView> toPendingBankStatementEstimateViews(List<PendingBankStatementEstimate> items) {
        List<PendingBankStatementEstimateView> views = new ArrayList<>();
        for (PendingBankStatementEstimate item : items) {
            views.add(toPendingBankStatementEstimateView(item));
        }
        return views;
    }

    public static double sumPendingBankStatementEstimateView(PendingBankStatementEstimateView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return (double) parsedTenorDays + (double) parsedWindowDays;
    }
}
