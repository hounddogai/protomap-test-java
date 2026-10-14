package com.acme.finance.cashmgmt.pool.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedPoolAssignmentViews {
    private WeightedPoolAssignmentViews() {}

    public static WeightedPoolAssignmentView toWeightedPoolAssignmentView(WeightedPoolAssignment item) {
        return new WeightedPoolAssignmentView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getName(), 80),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getCategory(),
                item.getInvoiceRef(),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedPoolAssignmentView> toWeightedPoolAssignmentViews(List<WeightedPoolAssignment> items) {
        List<WeightedPoolAssignmentView> views = new ArrayList<>();
        for (WeightedPoolAssignment item : items) {
            views.add(toWeightedPoolAssignmentView(item));
        }
        return views;
    }

    public static double sumWeightedPoolAssignmentView(WeightedPoolAssignmentView view) {
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedVersion = Integer.parseInt(view.version());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return parsedRatio + (double) parsedVersion + parsedThreshold;
    }
}
