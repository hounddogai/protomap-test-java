package com.acme.finance.credit.covenant.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CovenantPolicyViews {
    private CovenantPolicyViews() {}

    public static CovenantPolicyView toCovenantPolicyView(CovenantPolicy item) {
        return new CovenantPolicyView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getDescription(),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CovenantPolicyView> toCovenantPolicyViews(List<CovenantPolicy> items) {
        List<CovenantPolicyView> views = new ArrayList<>();
        for (CovenantPolicy item : items) {
            views.add(toCovenantPolicyView(item));
        }
        return views;
    }

    public static double sumCovenantPolicyView(CovenantPolicyView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return parsedExposure + (double) parsedGraceDays + parsedMaximum;
    }
}
