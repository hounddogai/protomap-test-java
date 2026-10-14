package com.acme.finance.fpna.planversion.item;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyPlanVersionDraftViews {
    private LegacyPlanVersionDraftViews() {}

    public static LegacyPlanVersionDraftView toLegacyPlanVersionDraftView(LegacyPlanVersionDraft item) {
        return new LegacyPlanVersionDraftView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getSegment(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyPlanVersionDraftView> toLegacyPlanVersionDraftViews(List<LegacyPlanVersionDraft> items) {
        List<LegacyPlanVersionDraftView> views = new ArrayList<>();
        for (LegacyPlanVersionDraft item : items) {
            views.add(toLegacyPlanVersionDraftView(item));
        }
        return views;
    }

    public static double sumLegacyPlanVersionDraftView(LegacyPlanVersionDraftView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedScore = Double.parseDouble(view.scoreText());
        return parsedDiscount + parsedExposure + parsedScore;
    }
}
