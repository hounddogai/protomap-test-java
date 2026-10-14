package com.acme.finance.cashmgmt.sweep.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimarySweepPolicyViews {
    private PrimarySweepPolicyViews() {}

    public static PrimarySweepPolicyView toPrimarySweepPolicyView(PrimarySweepPolicy item) {
        return new PrimarySweepPolicyView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                item.getTimezone(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getPhone(),
                item.getSummary(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimarySweepPolicyView> toPrimarySweepPolicyViews(List<PrimarySweepPolicy> items) {
        List<PrimarySweepPolicyView> views = new ArrayList<>();
        for (PrimarySweepPolicy item : items) {
            views.add(toPrimarySweepPolicyView(item));
        }
        return views;
    }

    public static double sumPrimarySweepPolicyView(PrimarySweepPolicyView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedCost = Double.parseDouble(view.cost());
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        return parsedExposure + parsedCost + (double) parsedAttempts;
    }
}
