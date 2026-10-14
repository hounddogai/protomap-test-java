package com.acme.finance.investor.capitalcall.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CapitalCallBatchViews {
    private CapitalCallBatchViews() {}

    public static CapitalCallBatchView toCapitalCallBatchView(CapitalCallBatch item) {
        return new CapitalCallBatchView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getQuantity()),
                Text.truncate(item.getEntityCode(), 80),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CapitalCallBatchView> toCapitalCallBatchViews(List<CapitalCallBatch> items) {
        List<CapitalCallBatchView> views = new ArrayList<>();
        for (CapitalCallBatch item : items) {
            views.add(toCapitalCallBatchView(item));
        }
        return views;
    }

    public static double sumCapitalCallBatchView(CapitalCallBatchView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        int parsedSequence = Integer.parseInt(view.sequenceText());
        return (double) parsedGraceDays + (double) parsedQuantity + (double) parsedSequence;
    }
}
