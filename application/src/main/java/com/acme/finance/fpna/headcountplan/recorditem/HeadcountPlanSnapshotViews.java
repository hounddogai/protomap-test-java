package com.acme.finance.fpna.headcountplan.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class HeadcountPlanSnapshotViews {
    private HeadcountPlanSnapshotViews() {}

    public static HeadcountPlanSnapshotView toHeadcountPlanSnapshotView(HeadcountPlanSnapshot item) {
        return new HeadcountPlanSnapshotView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getStartsAt()),
                Text.truncate(item.getLocale(), 64),
                Text.truncate(item.getFiscalPeriod(), 120),
                item.getTitle(),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getExternalRef(),
                Text.truncate(item.getReviewer(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<HeadcountPlanSnapshotView> toHeadcountPlanSnapshotViews(List<HeadcountPlanSnapshot> items) {
        List<HeadcountPlanSnapshotView> views = new ArrayList<>();
        for (HeadcountPlanSnapshot item : items) {
            views.add(toHeadcountPlanSnapshotView(item));
        }
        return views;
    }

    public static double sumHeadcountPlanSnapshotView(HeadcountPlanSnapshotView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        double parsedBudget = Double.parseDouble(view.budget());
        return (double) parsedBatchSize + (double) parsedStartsAt + parsedBudget;
    }
}
