package com.acme.finance.closeops.reconciliation.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReconciliationDraftViews {
    private ReconciliationDraftViews() {}

    public static ReconciliationDraftView toReconciliationDraftView(ReconciliationDraft item) {
        return new ReconciliationDraftView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 64),
                String.valueOf(item.isActive()),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReconciliationDraftView> toReconciliationDraftViews(List<ReconciliationDraft> items) {
        List<ReconciliationDraftView> views = new ArrayList<>();
        for (ReconciliationDraft item : items) {
            views.add(toReconciliationDraftView(item));
        }
        return views;
    }

    public static double sumReconciliationDraftView(ReconciliationDraftView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return (double) parsedBatchSize;
    }
}
