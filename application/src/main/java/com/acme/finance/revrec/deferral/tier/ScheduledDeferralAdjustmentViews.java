package com.acme.finance.revrec.deferral.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledDeferralAdjustmentViews {
    private ScheduledDeferralAdjustmentViews() {}

    public static ScheduledDeferralAdjustmentView toScheduledDeferralAdjustmentView(ScheduledDeferralAdjustment item) {
        return new ScheduledDeferralAdjustmentView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getLabel(), 120),
                Integer.toString(item.getRevision()),
                Text.truncate(item.getCategory(), 40),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledDeferralAdjustmentView> toScheduledDeferralAdjustmentViews(List<ScheduledDeferralAdjustment> items) {
        List<ScheduledDeferralAdjustmentView> views = new ArrayList<>();
        for (ScheduledDeferralAdjustment item : items) {
            views.add(toScheduledDeferralAdjustmentView(item));
        }
        return views;
    }

    public static double sumScheduledDeferralAdjustmentView(ScheduledDeferralAdjustmentView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedSequence = Integer.parseInt(view.sequenceText());
        return (double) parsedRevision + (double) parsedSequence;
    }
}
