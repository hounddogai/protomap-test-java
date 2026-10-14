package com.acme.finance.leasing.rightofuse.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUseOverrideViews {
    private RightOfUseOverrideViews() {}

    public static RightOfUseOverrideView toRightOfUseOverrideView(RightOfUseOverride item) {
        return new RightOfUseOverrideView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getLabel(), 120),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Text.truncate(item.getSegment(), 64),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RightOfUseOverrideView> toRightOfUseOverrideViews(List<RightOfUseOverride> items) {
        List<RightOfUseOverrideView> views = new ArrayList<>();
        for (RightOfUseOverride item : items) {
            views.add(toRightOfUseOverrideView(item));
        }
        return views;
    }

    public static double sumRightOfUseOverrideView(RightOfUseOverrideView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        double parsedThreshold = Double.parseDouble(view.threshold());
        double parsedBudget = Double.parseDouble(view.budget());
        return parsedMinimum + parsedThreshold + parsedBudget;
    }
}
