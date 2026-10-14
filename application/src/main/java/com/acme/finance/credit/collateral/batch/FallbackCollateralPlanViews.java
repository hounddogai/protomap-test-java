package com.acme.finance.credit.collateral.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackCollateralPlanViews {
    private FallbackCollateralPlanViews() {}

    public static FallbackCollateralPlanView toFallbackCollateralPlanView(FallbackCollateralPlan item) {
        return new FallbackCollateralPlanView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                Integer.toString(item.getDurationMinutes()),
                item.getInvoiceRef(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getTimezone(),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackCollateralPlanView> toFallbackCollateralPlanViews(List<FallbackCollateralPlan> items) {
        List<FallbackCollateralPlanView> views = new ArrayList<>();
        for (FallbackCollateralPlan item : items) {
            views.add(toFallbackCollateralPlanView(item));
        }
        return views;
    }

    public static double sumFallbackCollateralPlanView(FallbackCollateralPlanView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedLimit = Integer.parseInt(view.limit());
        return (double) parsedDurationMinutes + parsedFxRate + (double) parsedLimit;
    }
}
