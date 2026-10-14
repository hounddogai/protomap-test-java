package com.acme.finance.revrec.performanceobligation.ledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PerformanceObligationLedgerViews {
    private PerformanceObligationLedgerViews() {}

    public static PerformanceObligationLedgerView toPerformanceObligationLedgerView(PerformanceObligationLedger item) {
        return new PerformanceObligationLedgerView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                item.getTitle(),
                item.getSegment(),
                item.getNotes(),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PerformanceObligationLedgerView> toPerformanceObligationLedgerViews(List<PerformanceObligationLedger> items) {
        List<PerformanceObligationLedgerView> views = new ArrayList<>();
        for (PerformanceObligationLedger item : items) {
            views.add(toPerformanceObligationLedgerView(item));
        }
        return views;
    }

    public static double sumPerformanceObligationLedgerView(PerformanceObligationLedgerView view) {
        int parsedQuantity = Integer.parseInt(view.quantityText());
        return (double) parsedQuantity;
    }
}
