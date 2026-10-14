package com.acme.finance.spendctl.approvalchain.profile;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainAllocationViews {
    private ApprovalChainAllocationViews() {}

    public static ApprovalChainAllocationView toApprovalChainAllocationView(ApprovalChainAllocation item) {
        return new ApprovalChainAllocationView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getBatchSize()),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getPhone(),
                item.getInvoiceRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ApprovalChainAllocationView> toApprovalChainAllocationViews(List<ApprovalChainAllocation> items) {
        List<ApprovalChainAllocationView> views = new ArrayList<>();
        for (ApprovalChainAllocation item : items) {
            views.add(toApprovalChainAllocationView(item));
        }
        return views;
    }

    public static double sumApprovalChainAllocationView(ApprovalChainAllocationView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedBudget = Double.parseDouble(view.budget());
        return parsedTaxRate + (double) parsedBatchSize + parsedBudget;
    }
}
