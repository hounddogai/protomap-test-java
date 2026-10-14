package com.acme.finance.fpna.headcountplan.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class HeadcountPlanPreferenceViews {
    private HeadcountPlanPreferenceViews() {}

    public static HeadcountPlanPreferenceView toHeadcountPlanPreferenceView(HeadcountPlanPreference item) {
        return new HeadcountPlanPreferenceView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getLabel(), 120),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getUnit(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getStartsAt()),
                item.getChecksum(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<HeadcountPlanPreferenceView> toHeadcountPlanPreferenceViews(List<HeadcountPlanPreference> items) {
        List<HeadcountPlanPreferenceView> views = new ArrayList<>();
        for (HeadcountPlanPreference item : items) {
            views.add(toHeadcountPlanPreferenceView(item));
        }
        return views;
    }

    public static double sumHeadcountPlanPreferenceView(HeadcountPlanPreferenceView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        double parsedWeight = Double.parseDouble(view.weight());
        return (double) parsedGraceDays + parsedCeiling + parsedWeight;
    }
}
