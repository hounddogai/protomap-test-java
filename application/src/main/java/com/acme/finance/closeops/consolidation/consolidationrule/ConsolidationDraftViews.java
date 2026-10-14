package com.acme.finance.closeops.consolidation.consolidationrule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ConsolidationDraftViews {
    private ConsolidationDraftViews() {}

    public static ConsolidationDraftView toConsolidationDraftView(ConsolidationDraft item) {
        return new ConsolidationDraftView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getGlAccount(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getEntityCode(),
                String.valueOf(item.isActive()),
                item.getTitle(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ConsolidationDraftView> toConsolidationDraftViews(List<ConsolidationDraft> items) {
        List<ConsolidationDraftView> views = new ArrayList<>();
        for (ConsolidationDraft item : items) {
            views.add(toConsolidationDraftView(item));
        }
        return views;
    }

    public static double sumConsolidationDraftView(ConsolidationDraftView view) {
        double parsedRate = Double.parseDouble(view.rateText());
        double parsedRatio = Double.parseDouble(view.ratioText());
        return parsedRate + parsedRatio;
    }
}
