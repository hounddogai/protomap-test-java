package com.acme.finance.fpna.planversion.item;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PlanVersionDraftViews {
    private PlanVersionDraftViews() {}

    public static PlanVersionDraftView toPlanVersionDraftView(PlanVersionDraft item) {
        return new PlanVersionDraftView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getLabel(), 80),
                String.valueOf(item.isVisible()),
                item.getCurrency(),
                item.getTimezone(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Text.truncate(item.getTitle(), 80),
                Integer.toString(item.getQuantity()),
                Text.truncate(item.getReviewer(), 40),
                Integer.toString(item.getRevision()),
                Text.truncate(item.getOwnerId(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PlanVersionDraftView> toPlanVersionDraftViews(List<PlanVersionDraft> items) {
        List<PlanVersionDraftView> views = new ArrayList<>();
        for (PlanVersionDraft item : items) {
            views.add(toPlanVersionDraftView(item));
        }
        return views;
    }

    public static double sumPlanVersionDraftView(PlanVersionDraftView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedQuantity = Integer.parseInt(view.quantity());
        int parsedRevision = Integer.parseInt(view.revision());
        return parsedFxRate + (double) parsedQuantity + (double) parsedRevision;
    }
}
