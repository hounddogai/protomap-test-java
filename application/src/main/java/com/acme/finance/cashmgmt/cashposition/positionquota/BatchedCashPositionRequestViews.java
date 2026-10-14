package com.acme.finance.cashmgmt.cashposition.positionquota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedCashPositionRequestViews {
    private BatchedCashPositionRequestViews() {}

    public static BatchedCashPositionRequestView toBatchedCashPositionRequestView(BatchedCashPositionRequest item) {
        return new BatchedCashPositionRequestView(
                item.getCode(),
                item.getName(),
                item.getLedgerCode(),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getVersion()),
                item.getCurrency(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedCashPositionRequestView> toBatchedCashPositionRequestViews(List<BatchedCashPositionRequest> items) {
        List<BatchedCashPositionRequestView> views = new ArrayList<>();
        for (BatchedCashPositionRequest item : items) {
            views.add(toBatchedCashPositionRequestView(item));
        }
        return views;
    }

    public static double sumBatchedCashPositionRequestView(BatchedCashPositionRequestView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedVersion = Integer.parseInt(view.versionText());
        return (double) parsedExpiresAt + (double) parsedValueDate + (double) parsedVersion;
    }
}
