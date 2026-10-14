package com.acme.finance.spendctl.vendorspend.digest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedVendorSpendOverrideViews {
    private BatchedVendorSpendOverrideViews() {}

    public static BatchedVendorSpendOverrideView toBatchedVendorSpendOverrideView(BatchedVendorSpendOverride item) {
        return new BatchedVendorSpendOverrideView(
                item.getCode(),
                item.getName(),
                item.getCategory(),
                Integer.toString(item.getQuantity()),
                item.getPhone(),
                Integer.toString(item.getLimit()),
                item.getContactEmail(),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedVendorSpendOverrideView> toBatchedVendorSpendOverrideViews(List<BatchedVendorSpendOverride> items) {
        List<BatchedVendorSpendOverrideView> views = new ArrayList<>();
        for (BatchedVendorSpendOverride item : items) {
            views.add(toBatchedVendorSpendOverrideView(item));
        }
        return views;
    }

    public static double sumBatchedVendorSpendOverrideView(BatchedVendorSpendOverrideView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return (double) parsedQuantity + (double) parsedLimit + parsedInterestRate;
    }
}
