package com.acme.finance.leasing.remeasurement.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyRemeasurementClaimViews {
    private LegacyRemeasurementClaimViews() {}

    public static LegacyRemeasurementClaimView toLegacyRemeasurementClaimView(LegacyRemeasurementClaim item) {
        return new LegacyRemeasurementClaimView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                String.valueOf(item.isArchived()),
                item.getReviewer(),
                item.getTitle(),
                Integer.toString(item.getCreatedAt()),
                item.getLedgerCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyRemeasurementClaimView> toLegacyRemeasurementClaimViews(List<LegacyRemeasurementClaim> items) {
        List<LegacyRemeasurementClaimView> views = new ArrayList<>();
        for (LegacyRemeasurementClaim item : items) {
            views.add(toLegacyRemeasurementClaimView(item));
        }
        return views;
    }

    public static double sumLegacyRemeasurementClaimView(LegacyRemeasurementClaimView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return (double) parsedCreatedAt;
    }
}
