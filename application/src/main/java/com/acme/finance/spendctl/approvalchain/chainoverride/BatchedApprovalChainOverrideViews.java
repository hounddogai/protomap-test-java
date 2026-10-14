package com.acme.finance.spendctl.approvalchain.chainoverride;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedApprovalChainOverrideViews {
    private BatchedApprovalChainOverrideViews() {}

    public static BatchedApprovalChainOverrideView toBatchedApprovalChainOverrideView(BatchedApprovalChainOverride item) {
        return new BatchedApprovalChainOverrideView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getCountry(),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedApprovalChainOverrideView> toBatchedApprovalChainOverrideViews(List<BatchedApprovalChainOverride> items) {
        List<BatchedApprovalChainOverrideView> views = new ArrayList<>();
        for (BatchedApprovalChainOverride item : items) {
            views.add(toBatchedApprovalChainOverrideView(item));
        }
        return views;
    }

    public static double sumBatchedApprovalChainOverrideView(BatchedApprovalChainOverrideView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedWindowDays = Integer.parseInt(view.windowDaysText());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return (double) parsedCapacity + (double) parsedWindowDays + parsedPrincipal;
    }
}
