package com.acme.finance.fpna.planversion.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingPlanVersionItemViews {
    private PendingPlanVersionItemViews() {}

    public static PendingPlanVersionItemView toPendingPlanVersionItemView(PendingPlanVersionItem item) {
        return new PendingPlanVersionItemView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.isArchived()),
                item.getLedgerCode(),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingPlanVersionItemView> toPendingPlanVersionItemViews(List<PendingPlanVersionItem> items) {
        List<PendingPlanVersionItemView> views = new ArrayList<>();
        for (PendingPlanVersionItem item : items) {
            views.add(toPendingPlanVersionItemView(item));
        }
        return views;
    }

    public static double sumPendingPlanVersionItemView(PendingPlanVersionItemView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedPriority = Integer.parseInt(view.priorityText());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        return (double) parsedCreatedAt + (double) parsedPriority + (double) parsedUpdatedAt;
    }
}
