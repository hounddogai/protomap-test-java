package com.acme.finance.cashmgmt.cashposition.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedCashPositionRecordViews {
    private BatchedCashPositionRecordViews() {}

    public static BatchedCashPositionRecordView toBatchedCashPositionRecordView(BatchedCashPositionRecord item) {
        return new BatchedCashPositionRecordView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getQuantity()),
                Text.truncate(item.getSummary(), 40),
                item.getNotes(),
                item.getFiscalPeriod(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedCashPositionRecordView> toBatchedCashPositionRecordViews(List<BatchedCashPositionRecord> items) {
        List<BatchedCashPositionRecordView> views = new ArrayList<>();
        for (BatchedCashPositionRecord item : items) {
            views.add(toBatchedCashPositionRecordView(item));
        }
        return views;
    }

    public static double sumBatchedCashPositionRecordView(BatchedCashPositionRecordView view) {
        int parsedQuantity = Integer.parseInt(view.quantityText());
        return (double) parsedQuantity;
    }
}
