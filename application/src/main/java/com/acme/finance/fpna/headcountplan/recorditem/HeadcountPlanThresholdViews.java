package com.acme.finance.fpna.headcountplan.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class HeadcountPlanThresholdViews {
    private HeadcountPlanThresholdViews() {}

    public static HeadcountPlanThresholdView toHeadcountPlanThresholdView(HeadcountPlanThreshold item) {
        return new HeadcountPlanThresholdView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getWindowDays()),
                item.getChannel(),
                Text.truncate(item.getEntityCode(), 80),
                Text.truncate(item.getSegment(), 80),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Text.truncate(item.getCounterparty(), 80),
                item.getExternalRef(),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<HeadcountPlanThresholdView> toHeadcountPlanThresholdViews(List<HeadcountPlanThreshold> items) {
        List<HeadcountPlanThresholdView> views = new ArrayList<>();
        for (HeadcountPlanThreshold item : items) {
            views.add(toHeadcountPlanThresholdView(item));
        }
        return views;
    }

    public static double sumHeadcountPlanThresholdView(HeadcountPlanThresholdView view) {
        double parsedMinimum = Double.parseDouble(view.minimumText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return parsedMinimum + (double) parsedWindowDays + parsedMaximum;
    }
}
