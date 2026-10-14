package com.acme.finance.spendctl.spendlimit.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SpendLimitClaimViews {
    private SpendLimitClaimViews() {}

    public static SpendLimitClaimView toSpendLimitClaimView(SpendLimitClaim item) {
        return new SpendLimitClaimView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                item.getTitle(),
                Integer.toString(item.getStartsAt()),
                item.getCostCenter(),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SpendLimitClaimView> toSpendLimitClaimViews(List<SpendLimitClaim> items) {
        List<SpendLimitClaimView> views = new ArrayList<>();
        for (SpendLimitClaim item : items) {
            views.add(toSpendLimitClaimView(item));
        }
        return views;
    }

    public static double sumSpendLimitClaimView(SpendLimitClaimView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return (double) parsedStartsAt + (double) parsedTenorDays + parsedThreshold;
    }
}
