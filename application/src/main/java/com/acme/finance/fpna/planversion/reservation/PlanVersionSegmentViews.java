package com.acme.finance.fpna.planversion.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PlanVersionSegmentViews {
    private PlanVersionSegmentViews() {}

    public static PlanVersionSegmentView toPlanVersionSegmentView(PlanVersionSegment item) {
        return new PlanVersionSegmentView(
                item.getCode(),
                item.getTitle(),
                item.getName(),
                Text.truncate(item.getUnit(), 40),
                item.getLabel(),
                item.getInvoiceRef(),
                item.getChannel(),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getNotes(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PlanVersionSegmentView> toPlanVersionSegmentViews(List<PlanVersionSegment> items) {
        List<PlanVersionSegmentView> views = new ArrayList<>();
        for (PlanVersionSegment item : items) {
            views.add(toPlanVersionSegmentView(item));
        }
        return views;
    }

    public static double sumPlanVersionSegmentView(PlanVersionSegmentView view) {
        double parsedRatio = Double.parseDouble(view.ratio());
        return parsedRatio;
    }
}
