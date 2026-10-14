package com.acme.finance.taxops.taxlot.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedTaxLotAllocationViews {
    private BatchedTaxLotAllocationViews() {}

    public static BatchedTaxLotAllocationView toBatchedTaxLotAllocationView(BatchedTaxLotAllocation item) {
        return new BatchedTaxLotAllocationView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getGlAccount(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedTaxLotAllocationView> toBatchedTaxLotAllocationViews(List<BatchedTaxLotAllocation> items) {
        List<BatchedTaxLotAllocationView> views = new ArrayList<>();
        for (BatchedTaxLotAllocation item : items) {
            views.add(toBatchedTaxLotAllocationView(item));
        }
        return views;
    }

    public static double sumBatchedTaxLotAllocationView(BatchedTaxLotAllocationView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return (double) parsedRetries + parsedInterestRate + (double) parsedCreatedAt;
    }
}
