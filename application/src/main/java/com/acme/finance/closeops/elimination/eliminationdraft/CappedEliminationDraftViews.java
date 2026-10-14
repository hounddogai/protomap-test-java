package com.acme.finance.closeops.elimination.eliminationdraft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedEliminationDraftViews {
    private CappedEliminationDraftViews() {}

    public static CappedEliminationDraftView toCappedEliminationDraftView(CappedEliminationDraft item) {
        return new CappedEliminationDraftView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                Text.truncate(item.getCounterparty(), 40),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedEliminationDraftView> toCappedEliminationDraftViews(List<CappedEliminationDraft> items) {
        List<CappedEliminationDraftView> views = new ArrayList<>();
        for (CappedEliminationDraft item : items) {
            views.add(toCappedEliminationDraftView(item));
        }
        return views;
    }

    public static double sumCappedEliminationDraftView(CappedEliminationDraftView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        double parsedScore = Double.parseDouble(view.scoreText());
        double parsedExposure = Double.parseDouble(view.exposure());
        return parsedCeiling + parsedScore + parsedExposure;
    }
}
