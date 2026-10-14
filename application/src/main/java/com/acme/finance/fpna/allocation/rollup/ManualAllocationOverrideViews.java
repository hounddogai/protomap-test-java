package com.acme.finance.fpna.allocation.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualAllocationOverrideViews {
    private ManualAllocationOverrideViews() {}

    public static ManualAllocationOverrideView toManualAllocationOverrideView(ManualAllocationOverride item) {
        return new ManualAllocationOverrideView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Text.truncate(item.getTimezone(), 80),
                String.valueOf(item.isActive()),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualAllocationOverrideView> toManualAllocationOverrideViews(List<ManualAllocationOverride> items) {
        List<ManualAllocationOverrideView> views = new ArrayList<>();
        for (ManualAllocationOverride item : items) {
            views.add(toManualAllocationOverrideView(item));
        }
        return views;
    }

    public static double sumManualAllocationOverrideView(ManualAllocationOverrideView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedScore = Double.parseDouble(view.scoreText());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedExposure + parsedScore + parsedInterestRate;
    }
}
