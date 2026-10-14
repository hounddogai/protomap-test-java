package com.acme.finance.revrec.deferral.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryDeferralTierViews {
    private PrimaryDeferralTierViews() {}

    public static PrimaryDeferralTierView toPrimaryDeferralTierView(PrimaryDeferralTier item) {
        return new PrimaryDeferralTierView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryDeferralTierView> toPrimaryDeferralTierViews(List<PrimaryDeferralTier> items) {
        List<PrimaryDeferralTierView> views = new ArrayList<>();
        for (PrimaryDeferralTier item : items) {
            views.add(toPrimaryDeferralTierView(item));
        }
        return views;
    }

    public static double sumPrimaryDeferralTierView(PrimaryDeferralTierView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedRatio = Double.parseDouble(view.ratio());
        return (double) parsedCreatedAt + (double) parsedBatchSize + parsedRatio;
    }
}
