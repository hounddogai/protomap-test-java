package com.acme.finance.fpna.headcountplan.batch;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveHeadcountPlanBatchViews {
    private AdaptiveHeadcountPlanBatchViews() {}

    public static AdaptiveHeadcountPlanBatchView toAdaptiveHeadcountPlanBatchView(AdaptiveHeadcountPlanBatch item) {
        return new AdaptiveHeadcountPlanBatchView(
                item.getCode(),
                item.getLabel(),
                item.getSource(),
                Integer.toString(item.getRevision()),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveHeadcountPlanBatchView> toAdaptiveHeadcountPlanBatchViews(List<AdaptiveHeadcountPlanBatch> items) {
        List<AdaptiveHeadcountPlanBatchView> views = new ArrayList<>();
        for (AdaptiveHeadcountPlanBatch item : items) {
            views.add(toAdaptiveHeadcountPlanBatchView(item));
        }
        return views;
    }

    public static double sumAdaptiveHeadcountPlanBatchView(AdaptiveHeadcountPlanBatchView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        int parsedSequence = Integer.parseInt(view.sequence());
        return (double) parsedRevision + (double) parsedValueDate + (double) parsedSequence;
    }
}
