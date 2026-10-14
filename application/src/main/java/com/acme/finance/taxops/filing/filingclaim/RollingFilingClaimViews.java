package com.acme.finance.taxops.filing.filingclaim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingFilingClaimViews {
    private RollingFilingClaimViews() {}

    public static RollingFilingClaimView toRollingFilingClaimView(RollingFilingClaim item) {
        return new RollingFilingClaimView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                Integer.toString(item.getExpiresAt()),
                item.getCostCenter(),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingFilingClaimView> toRollingFilingClaimViews(List<RollingFilingClaim> items) {
        List<RollingFilingClaimView> views = new ArrayList<>();
        for (RollingFilingClaim item : items) {
            views.add(toRollingFilingClaimView(item));
        }
        return views;
    }

    public static double sumRollingFilingClaimView(RollingFilingClaimView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return (double) parsedExpiresAt + (double) parsedCreatedAt;
    }
}
