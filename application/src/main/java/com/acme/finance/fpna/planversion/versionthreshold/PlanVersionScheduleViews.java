package com.acme.finance.fpna.planversion.versionthreshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PlanVersionScheduleViews {
    private PlanVersionScheduleViews() {}

    public static PlanVersionScheduleView toPlanVersionScheduleView(PlanVersionSchedule item) {
        return new PlanVersionScheduleView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 120),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Text.truncate(item.getCounterparty(), 120),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PlanVersionScheduleView> toPlanVersionScheduleViews(List<PlanVersionSchedule> items) {
        List<PlanVersionScheduleView> views = new ArrayList<>();
        for (PlanVersionSchedule item : items) {
            views.add(toPlanVersionScheduleView(item));
        }
        return views;
    }

    public static double sumPlanVersionScheduleView(PlanVersionScheduleView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        return (double) parsedUpdatedAt + parsedPrincipal + parsedMinimum;
    }
}
