package com.acme.finance.regreport.submission.submissionadjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SubmissionCheckpointViews {
    private SubmissionCheckpointViews() {}

    public static SubmissionCheckpointView toSubmissionCheckpointView(SubmissionCheckpoint item) {
        return new SubmissionCheckpointView(
                item.getCode(),
                item.getTitle(),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getLedgerCode(),
                Integer.toString(item.getQuantity()),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getRegion(),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SubmissionCheckpointView> toSubmissionCheckpointViews(List<SubmissionCheckpoint> items) {
        List<SubmissionCheckpointView> views = new ArrayList<>();
        for (SubmissionCheckpoint item : items) {
            views.add(toSubmissionCheckpointView(item));
        }
        return views;
    }

    public static double sumSubmissionCheckpointView(SubmissionCheckpointView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        double parsedBudget = Double.parseDouble(view.budgetText());
        return parsedApprovalLimit + (double) parsedQuantity + parsedBudget;
    }
}
