package com.acme.finance.leasing.lease.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingLeasePolicyViews {
    private PendingLeasePolicyViews() {}

    public static PendingLeasePolicyView toPendingLeasePolicyView(PendingLeasePolicy item) {
        return new PendingLeasePolicyView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                Integer.toString(item.getBatchSize()),
                item.getInvoiceRef(),
                item.getReviewer(),
                item.getDescription(),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getEntityCode(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingLeasePolicyView> toPendingLeasePolicyViews(List<PendingLeasePolicy> items) {
        List<PendingLeasePolicyView> views = new ArrayList<>();
        for (PendingLeasePolicy item : items) {
            views.add(toPendingLeasePolicyView(item));
        }
        return views;
    }

    public static double sumPendingLeasePolicyView(PendingLeasePolicyView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedBatchSize + parsedPrincipal + parsedTaxRate;
    }
}
