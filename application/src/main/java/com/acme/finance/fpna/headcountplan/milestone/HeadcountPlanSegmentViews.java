package com.acme.finance.fpna.headcountplan.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class HeadcountPlanSegmentViews {
    private HeadcountPlanSegmentViews() {}

    public static HeadcountPlanSegmentView toHeadcountPlanSegmentView(HeadcountPlanSegment item) {
        return new HeadcountPlanSegmentView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getEntityCode(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<HeadcountPlanSegmentView> toHeadcountPlanSegmentViews(List<HeadcountPlanSegment> items) {
        List<HeadcountPlanSegmentView> views = new ArrayList<>();
        for (HeadcountPlanSegment item : items) {
            views.add(toHeadcountPlanSegmentView(item));
        }
        return views;
    }

    public static double sumHeadcountPlanSegmentView(HeadcountPlanSegmentView view) {
        double parsedScore = Double.parseDouble(view.score());
        int parsedWindowDays = Integer.parseInt(view.windowDaysText());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        return parsedScore + (double) parsedWindowDays + parsedPrincipal;
    }
}
