package com.acme.finance.spendctl.approvalchain.chainassignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedApprovalChainAssignmentViews {
    private BatchedApprovalChainAssignmentViews() {}

    public static BatchedApprovalChainAssignmentView toBatchedApprovalChainAssignmentView(BatchedApprovalChainAssignment item) {
        return new BatchedApprovalChainAssignmentView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getDurationMinutes()),
                item.getSegment(),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getValueDate()),
                Text.truncate(item.getLedgerCode(), 120),
                Integer.toString(item.getRetries()),
                item.getDescription(),
                item.getChannel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedApprovalChainAssignmentView> toBatchedApprovalChainAssignmentViews(List<BatchedApprovalChainAssignment> items) {
        List<BatchedApprovalChainAssignmentView> views = new ArrayList<>();
        for (BatchedApprovalChainAssignment item : items) {
            views.add(toBatchedApprovalChainAssignmentView(item));
        }
        return views;
    }

    public static double sumBatchedApprovalChainAssignmentView(BatchedApprovalChainAssignmentView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        int parsedRetries = Integer.parseInt(view.retriesText());
        return (double) parsedDurationMinutes + (double) parsedValueDate + (double) parsedRetries;
    }
}
