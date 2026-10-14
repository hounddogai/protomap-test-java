package com.acme.finance.fpna.headcountplan.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedHeadcountPlanPreferenceViews {
    private BatchedHeadcountPlanPreferenceViews() {}

    public static BatchedHeadcountPlanPreferenceView toBatchedHeadcountPlanPreferenceView(BatchedHeadcountPlanPreference item) {
        return new BatchedHeadcountPlanPreferenceView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                item.getSource(),
                Text.truncate(item.getTitle(), 64),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getCreatedAt()),
                item.getSummary(),
                Integer.toString(item.getRetries()),
                item.getUnit(),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedHeadcountPlanPreferenceView> toBatchedHeadcountPlanPreferenceViews(List<BatchedHeadcountPlanPreference> items) {
        List<BatchedHeadcountPlanPreferenceView> views = new ArrayList<>();
        for (BatchedHeadcountPlanPreference item : items) {
            views.add(toBatchedHeadcountPlanPreferenceView(item));
        }
        return views;
    }

    public static double sumBatchedHeadcountPlanPreferenceView(BatchedHeadcountPlanPreferenceView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedRetries = Integer.parseInt(view.retries());
        return (double) parsedTenorDays + (double) parsedCreatedAt + (double) parsedRetries;
    }
}
