package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingHeadcountPlanCheckpointViews {
    private PendingHeadcountPlanCheckpointViews() {}

    public static PendingHeadcountPlanCheckpointView toPendingHeadcountPlanCheckpointView(PendingHeadcountPlanCheckpoint item) {
        return new PendingHeadcountPlanCheckpointView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getRevision()),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingHeadcountPlanCheckpointView> toPendingHeadcountPlanCheckpointViews(List<PendingHeadcountPlanCheckpoint> items) {
        List<PendingHeadcountPlanCheckpointView> views = new ArrayList<>();
        for (PendingHeadcountPlanCheckpoint item : items) {
            views.add(toPendingHeadcountPlanCheckpointView(item));
        }
        return views;
    }

    public static double sumPendingHeadcountPlanCheckpointView(PendingHeadcountPlanCheckpointView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return (double) parsedGraceDays + (double) parsedRevision + parsedPrincipal;
    }
}
