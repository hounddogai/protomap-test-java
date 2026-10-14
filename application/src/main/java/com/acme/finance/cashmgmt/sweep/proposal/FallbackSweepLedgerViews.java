package com.acme.finance.cashmgmt.sweep.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackSweepLedgerViews {
    private FallbackSweepLedgerViews() {}

    public static FallbackSweepLedgerView toFallbackSweepLedgerView(FallbackSweepLedger item) {
        return new FallbackSweepLedgerView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                item.getSummary(),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackSweepLedgerView> toFallbackSweepLedgerViews(List<FallbackSweepLedger> items) {
        List<FallbackSweepLedgerView> views = new ArrayList<>();
        for (FallbackSweepLedger item : items) {
            views.add(toFallbackSweepLedgerView(item));
        }
        return views;
    }

    public static double sumFallbackSweepLedgerView(FallbackSweepLedgerView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedVersion = Integer.parseInt(view.version());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return (double) parsedWindowDays + (double) parsedVersion + parsedPrincipal;
    }
}
