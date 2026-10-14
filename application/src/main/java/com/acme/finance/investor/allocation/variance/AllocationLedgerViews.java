package com.acme.finance.investor.allocation.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationLedgerViews {
    private AllocationLedgerViews() {}

    public static AllocationLedgerView toAllocationLedgerView(AllocationLedger item) {
        return new AllocationLedgerView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getName(), 40),
                Text.truncate(item.getPhone(), 64),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getLedgerCode(),
                Text.truncate(item.getSummary(), 120),
                Integer.toString(item.getRevision()),
                item.getInvoiceRef(),
                item.getReviewer(),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationLedgerView> toAllocationLedgerViews(List<AllocationLedger> items) {
        List<AllocationLedgerView> views = new ArrayList<>();
        for (AllocationLedger item : items) {
            views.add(toAllocationLedgerView(item));
        }
        return views;
    }

    public static double sumAllocationLedgerView(AllocationLedgerView view) {
        double parsedExposure = Double.parseDouble(view.exposureText());
        int parsedRevision = Integer.parseInt(view.revisionText());
        int parsedRetries = Integer.parseInt(view.retries());
        return parsedExposure + (double) parsedRevision + (double) parsedRetries;
    }
}
