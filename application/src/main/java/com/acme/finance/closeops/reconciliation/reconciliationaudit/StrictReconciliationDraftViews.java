package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictReconciliationDraftViews {
    private StrictReconciliationDraftViews() {}

    public static StrictReconciliationDraftView toStrictReconciliationDraftView(StrictReconciliationDraft item) {
        return new StrictReconciliationDraftView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Text.truncate(item.getLedgerCode(), 80),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.isApproved()),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictReconciliationDraftView> toStrictReconciliationDraftViews(List<StrictReconciliationDraft> items) {
        List<StrictReconciliationDraftView> views = new ArrayList<>();
        for (StrictReconciliationDraft item : items) {
            views.add(toStrictReconciliationDraftView(item));
        }
        return views;
    }

    public static double sumStrictReconciliationDraftView(StrictReconciliationDraftView view) {
        double parsedRatio = Double.parseDouble(view.ratioText());
        double parsedMargin = Double.parseDouble(view.margin());
        return parsedRatio + parsedMargin;
    }
}
