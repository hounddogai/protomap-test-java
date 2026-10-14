package com.acme.finance.closeops.consolidation.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingConsolidationDraftViews {
    private PendingConsolidationDraftViews() {}

    public static PendingConsolidationDraftView toPendingConsolidationDraftView(PendingConsolidationDraft item) {
        return new PendingConsolidationDraftView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingConsolidationDraftView> toPendingConsolidationDraftViews(List<PendingConsolidationDraft> items) {
        List<PendingConsolidationDraftView> views = new ArrayList<>();
        for (PendingConsolidationDraft item : items) {
            views.add(toPendingConsolidationDraftView(item));
        }
        return views;
    }

    public static double sumPendingConsolidationDraftView(PendingConsolidationDraftView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        double parsedRate = Double.parseDouble(view.rate());
        return (double) parsedLimit + parsedCeiling + parsedRate;
    }
}
