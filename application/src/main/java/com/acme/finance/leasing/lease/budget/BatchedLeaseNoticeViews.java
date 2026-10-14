package com.acme.finance.leasing.lease.budget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedLeaseNoticeViews {
    private BatchedLeaseNoticeViews() {}

    public static BatchedLeaseNoticeView toBatchedLeaseNoticeView(BatchedLeaseNotice item) {
        return new BatchedLeaseNoticeView(
                item.getCode(),
                item.getLabel(),
                item.getSegment(),
                Integer.toString(item.getAttempts()),
                item.getSummary(),
                String.valueOf(item.isArchived()),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedLeaseNoticeView> toBatchedLeaseNoticeViews(List<BatchedLeaseNotice> items) {
        List<BatchedLeaseNoticeView> views = new ArrayList<>();
        for (BatchedLeaseNotice item : items) {
            views.add(toBatchedLeaseNoticeView(item));
        }
        return views;
    }

    public static double sumBatchedLeaseNoticeView(BatchedLeaseNoticeView view) {
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        double parsedRate = Double.parseDouble(view.rate());
        return (double) parsedAttempts + parsedRate;
    }
}
