package com.acme.finance.cashmgmt.cashposition.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedCashPositionAllocationViews {
    private BatchedCashPositionAllocationViews() {}

    public static BatchedCashPositionAllocationView toBatchedCashPositionAllocationView(BatchedCashPositionAllocation item) {
        return new BatchedCashPositionAllocationView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getCounterparty(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedCashPositionAllocationView> toBatchedCashPositionAllocationViews(List<BatchedCashPositionAllocation> items) {
        List<BatchedCashPositionAllocationView> views = new ArrayList<>();
        for (BatchedCashPositionAllocation item : items) {
            views.add(toBatchedCashPositionAllocationView(item));
        }
        return views;
    }

    public static double sumBatchedCashPositionAllocationView(BatchedCashPositionAllocationView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return parsedApprovalLimit;
    }
}
