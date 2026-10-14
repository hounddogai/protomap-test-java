package com.acme.finance.fpna.allocation.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientAllocationEstimateViews {
    private LenientAllocationEstimateViews() {}

    public static LenientAllocationEstimateView toLenientAllocationEstimateView(LenientAllocationEstimate item) {
        return new LenientAllocationEstimateView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                Integer.toString(item.getVersion()),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientAllocationEstimateView> toLenientAllocationEstimateViews(List<LenientAllocationEstimate> items) {
        List<LenientAllocationEstimateView> views = new ArrayList<>();
        for (LenientAllocationEstimate item : items) {
            views.add(toLenientAllocationEstimateView(item));
        }
        return views;
    }

    public static double sumLenientAllocationEstimateView(LenientAllocationEstimateView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        double parsedMaximum = Double.parseDouble(view.maximum());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return (double) parsedVersion + parsedMaximum + parsedCeiling;
    }
}
