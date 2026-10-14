package com.acme.finance.credit.covenant.audit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedCovenantNoticeViews {
    private BatchedCovenantNoticeViews() {}

    public static BatchedCovenantNoticeView toBatchedCovenantNoticeView(BatchedCovenantNotice item) {
        return new BatchedCovenantNoticeView(
                item.getCode(),
                item.getName(),
                item.getPhone(),
                item.getTimezone(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getSegment(),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getLocale(),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedCovenantNoticeView> toBatchedCovenantNoticeViews(List<BatchedCovenantNotice> items) {
        List<BatchedCovenantNoticeView> views = new ArrayList<>();
        for (BatchedCovenantNotice item : items) {
            views.add(toBatchedCovenantNoticeView(item));
        }
        return views;
    }

    public static double sumBatchedCovenantNoticeView(BatchedCovenantNoticeView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedRate = Double.parseDouble(view.rate());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return parsedDiscount + parsedRate + (double) parsedQuantity;
    }
}
