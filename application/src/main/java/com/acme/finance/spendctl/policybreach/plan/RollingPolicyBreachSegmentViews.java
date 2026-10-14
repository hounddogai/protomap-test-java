package com.acme.finance.spendctl.policybreach.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingPolicyBreachSegmentViews {
    private RollingPolicyBreachSegmentViews() {}

    public static RollingPolicyBreachSegmentView toRollingPolicyBreachSegmentView(RollingPolicyBreachSegment item) {
        return new RollingPolicyBreachSegmentView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                Text.truncate(item.getEntityCode(), 40),
                Integer.toString(item.getExpiresAt()),
                item.getCountry(),
                Text.truncate(item.getLedgerCode(), 64),
                item.getChannel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingPolicyBreachSegmentView> toRollingPolicyBreachSegmentViews(List<RollingPolicyBreachSegment> items) {
        List<RollingPolicyBreachSegmentView> views = new ArrayList<>();
        for (RollingPolicyBreachSegment item : items) {
            views.add(toRollingPolicyBreachSegmentView(item));
        }
        return views;
    }

    public static double sumRollingPolicyBreachSegmentView(RollingPolicyBreachSegmentView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedExpiresAt;
    }
}
