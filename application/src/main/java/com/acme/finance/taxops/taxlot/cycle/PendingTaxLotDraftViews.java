package com.acme.finance.taxops.taxlot.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingTaxLotDraftViews {
    private PendingTaxLotDraftViews() {}

    public static PendingTaxLotDraftView toPendingTaxLotDraftView(PendingTaxLotDraft item) {
        return new PendingTaxLotDraftView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getStartsAt()),
                item.getGlAccount(),
                Integer.toString(item.getTenorDays()),
                Text.truncate(item.getLabel(), 64),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingTaxLotDraftView> toPendingTaxLotDraftViews(List<PendingTaxLotDraft> items) {
        List<PendingTaxLotDraftView> views = new ArrayList<>();
        for (PendingTaxLotDraft item : items) {
            views.add(toPendingTaxLotDraftView(item));
        }
        return views;
    }

    public static double sumPendingTaxLotDraftView(PendingTaxLotDraftView view) {
        double parsedScore = Double.parseDouble(view.scoreText());
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return parsedScore + parsedThreshold + (double) parsedStartsAt;
    }
}
