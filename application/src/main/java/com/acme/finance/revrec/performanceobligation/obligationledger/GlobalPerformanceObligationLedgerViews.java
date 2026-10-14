package com.acme.finance.revrec.performanceobligation.obligationledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalPerformanceObligationLedgerViews {
    private GlobalPerformanceObligationLedgerViews() {}

    public static GlobalPerformanceObligationLedgerView toGlobalPerformanceObligationLedgerView(GlobalPerformanceObligationLedger item) {
        return new GlobalPerformanceObligationLedgerView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                Text.truncate(item.getSource(), 40),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalPerformanceObligationLedgerView> toGlobalPerformanceObligationLedgerViews(List<GlobalPerformanceObligationLedger> items) {
        List<GlobalPerformanceObligationLedgerView> views = new ArrayList<>();
        for (GlobalPerformanceObligationLedger item : items) {
            views.add(toGlobalPerformanceObligationLedgerView(item));
        }
        return views;
    }

    public static double sumGlobalPerformanceObligationLedgerView(GlobalPerformanceObligationLedgerView view) {
        double parsedMargin = Double.parseDouble(view.marginText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedRevision = Integer.parseInt(view.revision());
        return parsedMargin + (double) parsedWindowDays + (double) parsedRevision;
    }
}
