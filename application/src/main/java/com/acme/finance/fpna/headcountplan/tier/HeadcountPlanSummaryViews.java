package com.acme.finance.fpna.headcountplan.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class HeadcountPlanSummaryViews {
    private HeadcountPlanSummaryViews() {}

    public static HeadcountPlanSummaryView toHeadcountPlanSummaryView(HeadcountPlanSummary item) {
        return new HeadcountPlanSummaryView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getTitle(), 64),
                Text.truncate(item.getDescription(), 40),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<HeadcountPlanSummaryView> toHeadcountPlanSummaryViews(List<HeadcountPlanSummary> items) {
        List<HeadcountPlanSummaryView> views = new ArrayList<>();
        for (HeadcountPlanSummary item : items) {
            views.add(toHeadcountPlanSummaryView(item));
        }
        return views;
    }

    public static double sumHeadcountPlanSummaryView(HeadcountPlanSummaryView view) {
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        return (double) parsedValueDate + (double) parsedEndsAt + (double) parsedCreatedAt;
    }
}
