package com.acme.finance.leasing.rightofuse.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedRightOfUseAllocationViews {
    private WeightedRightOfUseAllocationViews() {}

    public static WeightedRightOfUseAllocationView toWeightedRightOfUseAllocationView(WeightedRightOfUseAllocation item) {
        return new WeightedRightOfUseAllocationView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Text.truncate(item.getSource(), 80),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedRightOfUseAllocationView> toWeightedRightOfUseAllocationViews(List<WeightedRightOfUseAllocation> items) {
        List<WeightedRightOfUseAllocationView> views = new ArrayList<>();
        for (WeightedRightOfUseAllocation item : items) {
            views.add(toWeightedRightOfUseAllocationView(item));
        }
        return views;
    }

    public static double sumWeightedRightOfUseAllocationView(WeightedRightOfUseAllocationView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        double parsedWeight = Double.parseDouble(view.weight());
        return parsedCeiling + parsedWeight;
    }
}
