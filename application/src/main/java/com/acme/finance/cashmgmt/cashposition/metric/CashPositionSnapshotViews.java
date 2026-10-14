package com.acme.finance.cashmgmt.cashposition.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CashPositionSnapshotViews {
    private CashPositionSnapshotViews() {}

    public static CashPositionSnapshotView toCashPositionSnapshotView(CashPositionSnapshot item) {
        return new CashPositionSnapshotView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                Integer.toString(item.getBatchSize()),
                Text.truncate(item.getInvoiceRef(), 120),
                Integer.toString(item.getGraceDays()),
                item.getRegion(),
                item.getContactEmail(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CashPositionSnapshotView> toCashPositionSnapshotViews(List<CashPositionSnapshot> items) {
        List<CashPositionSnapshotView> views = new ArrayList<>();
        for (CashPositionSnapshot item : items) {
            views.add(toCashPositionSnapshotView(item));
        }
        return views;
    }

    public static double sumCashPositionSnapshotView(CashPositionSnapshotView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        return (double) parsedBatchSize + (double) parsedGraceDays;
    }
}
