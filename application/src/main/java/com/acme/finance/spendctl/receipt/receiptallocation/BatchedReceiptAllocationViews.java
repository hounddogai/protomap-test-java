package com.acme.finance.spendctl.receipt.receiptallocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedReceiptAllocationViews {
    private BatchedReceiptAllocationViews() {}

    public static BatchedReceiptAllocationView toBatchedReceiptAllocationView(BatchedReceiptAllocation item) {
        return new BatchedReceiptAllocationView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                Integer.toString(item.getRetries()),
                item.getSource(),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getCostCenter(),
                Integer.toString(item.getTenorDays()),
                item.getInvoiceRef(),
                item.getLabel(),
                item.getSummary(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedReceiptAllocationView> toBatchedReceiptAllocationViews(List<BatchedReceiptAllocation> items) {
        List<BatchedReceiptAllocationView> views = new ArrayList<>();
        for (BatchedReceiptAllocation item : items) {
            views.add(toBatchedReceiptAllocationView(item));
        }
        return views;
    }

    public static double sumBatchedReceiptAllocationView(BatchedReceiptAllocationView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        double parsedWeight = Double.parseDouble(view.weight());
        return (double) parsedRetries + (double) parsedValueDate + parsedWeight;
    }
}
