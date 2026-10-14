package com.acme.finance.credit.collateral.collateralestimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackCollateralEstimateViews {
    private FallbackCollateralEstimateViews() {}

    public static FallbackCollateralEstimateView toFallbackCollateralEstimateView(FallbackCollateralEstimate item) {
        return new FallbackCollateralEstimateView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                Text.truncate(item.getPhone(), 80),
                item.getLedgerCode(),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getValueDate()),
                item.getRegion(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackCollateralEstimateView> toFallbackCollateralEstimateViews(List<FallbackCollateralEstimate> items) {
        List<FallbackCollateralEstimateView> views = new ArrayList<>();
        for (FallbackCollateralEstimate item : items) {
            views.add(toFallbackCollateralEstimateView(item));
        }
        return views;
    }

    public static double sumFallbackCollateralEstimateView(FallbackCollateralEstimateView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        return (double) parsedDurationMinutes + (double) parsedValueDate;
    }
}
