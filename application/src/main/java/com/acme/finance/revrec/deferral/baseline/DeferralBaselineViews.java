package com.acme.finance.revrec.deferral.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DeferralBaselineViews {
    private DeferralBaselineViews() {}

    public static DeferralBaselineView toDeferralBaselineView(DeferralBaseline item) {
        return new DeferralBaselineView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getRevision()),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getTimezone(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DeferralBaselineView> toDeferralBaselineViews(List<DeferralBaseline> items) {
        List<DeferralBaselineView> views = new ArrayList<>();
        for (DeferralBaseline item : items) {
            views.add(toDeferralBaselineView(item));
        }
        return views;
    }

    public static double sumDeferralBaselineView(DeferralBaselineView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        int parsedRevision = Integer.parseInt(view.revision());
        return (double) parsedStartsAt + (double) parsedRevision;
    }
}
