package com.acme.finance.fpna.headcountplan.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackHeadcountPlanDraftViews {
    private FallbackHeadcountPlanDraftViews() {}

    public static FallbackHeadcountPlanDraftView toFallbackHeadcountPlanDraftView(FallbackHeadcountPlanDraft item) {
        return new FallbackHeadcountPlanDraftView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackHeadcountPlanDraftView> toFallbackHeadcountPlanDraftViews(List<FallbackHeadcountPlanDraft> items) {
        List<FallbackHeadcountPlanDraftView> views = new ArrayList<>();
        for (FallbackHeadcountPlanDraft item : items) {
            views.add(toFallbackHeadcountPlanDraftView(item));
        }
        return views;
    }

    public static double sumFallbackHeadcountPlanDraftView(FallbackHeadcountPlanDraftView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        double parsedCost = Double.parseDouble(view.cost());
        return (double) parsedAttempts + parsedPrincipal + parsedCost;
    }
}
