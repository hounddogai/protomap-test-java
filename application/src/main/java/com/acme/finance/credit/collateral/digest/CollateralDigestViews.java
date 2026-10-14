package com.acme.finance.credit.collateral.digest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CollateralDigestViews {
    private CollateralDigestViews() {}

    public static CollateralDigestView toCollateralDigestView(CollateralDigest item) {
        return new CollateralDigestView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.isApproved()),
                item.getNotes(),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CollateralDigestView> toCollateralDigestViews(List<CollateralDigest> items) {
        List<CollateralDigestView> views = new ArrayList<>();
        for (CollateralDigest item : items) {
            views.add(toCollateralDigestView(item));
        }
        return views;
    }

    public static double sumCollateralDigestView(CollateralDigestView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return parsedThreshold + (double) parsedUpdatedAt + (double) parsedValueDate;
    }
}
