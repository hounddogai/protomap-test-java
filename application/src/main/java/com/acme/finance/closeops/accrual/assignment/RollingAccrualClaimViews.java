package com.acme.finance.closeops.accrual.assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingAccrualClaimViews {
    private RollingAccrualClaimViews() {}

    public static RollingAccrualClaimView toRollingAccrualClaimView(RollingAccrualClaim item) {
        return new RollingAccrualClaimView(
                item.getCode(),
                item.getName(),
                item.getSegment(),
                item.getCountry(),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getValueDate()),
                item.getUnit(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingAccrualClaimView> toRollingAccrualClaimViews(List<RollingAccrualClaim> items) {
        List<RollingAccrualClaimView> views = new ArrayList<>();
        for (RollingAccrualClaim item : items) {
            views.add(toRollingAccrualClaimView(item));
        }
        return views;
    }

    public static double sumRollingAccrualClaimView(RollingAccrualClaimView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return (double) parsedCreatedAt + (double) parsedAttempts + (double) parsedValueDate;
    }
}
