package com.acme.finance.revrec.deferral.schedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalDeferralBatchViews {
    private GlobalDeferralBatchViews() {}

    public static GlobalDeferralBatchView toGlobalDeferralBatchView(GlobalDeferralBatch item) {
        return new GlobalDeferralBatchView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 80),
                String.valueOf(item.isVisible()),
                item.getContactEmail(),
                item.getSegment(),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getStartsAt()),
                item.getFiscalPeriod(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalDeferralBatchView> toGlobalDeferralBatchViews(List<GlobalDeferralBatch> items) {
        List<GlobalDeferralBatchView> views = new ArrayList<>();
        for (GlobalDeferralBatch item : items) {
            views.add(toGlobalDeferralBatchView(item));
        }
        return views;
    }

    public static double sumGlobalDeferralBatchView(GlobalDeferralBatchView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        return (double) parsedUpdatedAt + (double) parsedStartsAt;
    }
}
