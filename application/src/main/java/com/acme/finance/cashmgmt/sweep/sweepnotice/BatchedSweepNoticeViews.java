package com.acme.finance.cashmgmt.sweep.sweepnotice;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedSweepNoticeViews {
    private BatchedSweepNoticeViews() {}

    public static BatchedSweepNoticeView toBatchedSweepNoticeView(BatchedSweepNotice item) {
        return new BatchedSweepNoticeView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedSweepNoticeView> toBatchedSweepNoticeViews(List<BatchedSweepNotice> items) {
        List<BatchedSweepNoticeView> views = new ArrayList<>();
        for (BatchedSweepNotice item : items) {
            views.add(toBatchedSweepNoticeView(item));
        }
        return views;
    }

    public static double sumBatchedSweepNoticeView(BatchedSweepNoticeView view) {
        int parsedSequence = Integer.parseInt(view.sequenceText());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        return (double) parsedSequence + parsedInterestRate + parsedApprovalLimit;
    }
}
