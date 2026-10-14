package com.acme.finance.fpna.planversion.proposal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryPlanVersionDigestViews {
    private PrimaryPlanVersionDigestViews() {}

    public static PrimaryPlanVersionDigestView toPrimaryPlanVersionDigestView(PrimaryPlanVersionDigest item) {
        return new PrimaryPlanVersionDigestView(
                item.getCode(),
                item.getLabel(),
                String.valueOf(item.isArchived()),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getUpdatedAt()),
                item.getGlAccount(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryPlanVersionDigestView> toPrimaryPlanVersionDigestViews(List<PrimaryPlanVersionDigest> items) {
        List<PrimaryPlanVersionDigestView> views = new ArrayList<>();
        for (PrimaryPlanVersionDigest item : items) {
            views.add(toPrimaryPlanVersionDigestView(item));
        }
        return views;
    }

    public static double sumPrimaryPlanVersionDigestView(PrimaryPlanVersionDigestView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        double parsedRatio = Double.parseDouble(view.ratio());
        double parsedDiscount = Double.parseDouble(view.discount());
        return (double) parsedUpdatedAt + parsedRatio + parsedDiscount;
    }
}
