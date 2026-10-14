package com.acme.finance.investor.allocation.item;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualAllocationLedgerViews {
    private ManualAllocationLedgerViews() {}

    public static ManualAllocationLedgerView toManualAllocationLedgerView(ManualAllocationLedger item) {
        return new ManualAllocationLedgerView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Text.truncate(item.getRegion(), 64),
                Integer.toString(item.getRetries()),
                item.getLabel(),
                String.valueOf(item.isVisible()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualAllocationLedgerView> toManualAllocationLedgerViews(List<ManualAllocationLedger> items) {
        List<ManualAllocationLedgerView> views = new ArrayList<>();
        for (ManualAllocationLedger item : items) {
            views.add(toManualAllocationLedgerView(item));
        }
        return views;
    }

    public static double sumManualAllocationLedgerView(ManualAllocationLedgerView view) {
        double parsedMargin = Double.parseDouble(view.marginText());
        int parsedRetries = Integer.parseInt(view.retries());
        return parsedMargin + (double) parsedRetries;
    }
}
