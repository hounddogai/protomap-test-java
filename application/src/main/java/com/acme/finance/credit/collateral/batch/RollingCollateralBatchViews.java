package com.acme.finance.credit.collateral.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingCollateralBatchViews {
    private RollingCollateralBatchViews() {}

    public static RollingCollateralBatchView toRollingCollateralBatchView(RollingCollateralBatch item) {
        return new RollingCollateralBatchView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                item.getContactEmail(),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getLocale(),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingCollateralBatchView> toRollingCollateralBatchViews(List<RollingCollateralBatch> items) {
        List<RollingCollateralBatchView> views = new ArrayList<>();
        for (RollingCollateralBatch item : items) {
            views.add(toRollingCollateralBatchView(item));
        }
        return views;
    }

    public static double sumRollingCollateralBatchView(RollingCollateralBatchView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedMaximum = Double.parseDouble(view.maximumText());
        int parsedVersion = Integer.parseInt(view.version());
        return (double) parsedEndsAt + parsedMaximum + (double) parsedVersion;
    }
}
