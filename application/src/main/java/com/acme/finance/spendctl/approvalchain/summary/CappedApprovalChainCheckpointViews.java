package com.acme.finance.spendctl.approvalchain.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedApprovalChainCheckpointViews {
    private CappedApprovalChainCheckpointViews() {}

    public static CappedApprovalChainCheckpointView toCappedApprovalChainCheckpointView(CappedApprovalChainCheckpoint item) {
        return new CappedApprovalChainCheckpointView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedApprovalChainCheckpointView> toCappedApprovalChainCheckpointViews(List<CappedApprovalChainCheckpoint> items) {
        List<CappedApprovalChainCheckpointView> views = new ArrayList<>();
        for (CappedApprovalChainCheckpoint item : items) {
            views.add(toCappedApprovalChainCheckpointView(item));
        }
        return views;
    }

    public static double sumCappedApprovalChainCheckpointView(CappedApprovalChainCheckpointView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return (double) parsedAttempts + (double) parsedBookingDate + (double) parsedBatchSize;
    }
}
