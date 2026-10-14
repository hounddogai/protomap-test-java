package com.acme.finance.fpna.headcountplan.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientHeadcountPlanSummaryViews {
    private LenientHeadcountPlanSummaryViews() {}

    public static LenientHeadcountPlanSummaryView toLenientHeadcountPlanSummaryView(LenientHeadcountPlanSummary item) {
        return new LenientHeadcountPlanSummaryView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getLabel(),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientHeadcountPlanSummaryView> toLenientHeadcountPlanSummaryViews(List<LenientHeadcountPlanSummary> items) {
        List<LenientHeadcountPlanSummaryView> views = new ArrayList<>();
        for (LenientHeadcountPlanSummary item : items) {
            views.add(toLenientHeadcountPlanSummaryView(item));
        }
        return views;
    }

    public static double sumLenientHeadcountPlanSummaryView(LenientHeadcountPlanSummaryView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return parsedFloorValue + (double) parsedCapacity;
    }
}
