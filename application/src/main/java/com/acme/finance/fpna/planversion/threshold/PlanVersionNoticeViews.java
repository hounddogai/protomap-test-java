package com.acme.finance.fpna.planversion.threshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PlanVersionNoticeViews {
    private PlanVersionNoticeViews() {}

    public static PlanVersionNoticeView toPlanVersionNoticeView(PlanVersionNotice item) {
        return new PlanVersionNoticeView(
                item.getCode(),
                item.getLabel(),
                item.getSegment(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PlanVersionNoticeView> toPlanVersionNoticeViews(List<PlanVersionNotice> items) {
        List<PlanVersionNoticeView> views = new ArrayList<>();
        for (PlanVersionNotice item : items) {
            views.add(toPlanVersionNoticeView(item));
        }
        return views;
    }

    public static double sumPlanVersionNoticeView(PlanVersionNoticeView view) {
        double parsedMaximum = Double.parseDouble(view.maximum());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return parsedMaximum + (double) parsedQuantity;
    }
}
