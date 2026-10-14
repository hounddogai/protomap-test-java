package com.acme.finance.fpna.planversion.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PlanVersionGroupViews {
    private PlanVersionGroupViews() {}

    public static PlanVersionGroupView toPlanVersionGroupView(PlanVersionGroup item) {
        return new PlanVersionGroupView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Text.truncate(item.getNotes(), 120),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PlanVersionGroupView> toPlanVersionGroupViews(List<PlanVersionGroup> items) {
        List<PlanVersionGroupView> views = new ArrayList<>();
        for (PlanVersionGroup item : items) {
            views.add(toPlanVersionGroupView(item));
        }
        return views;
    }

    public static double sumPlanVersionGroupView(PlanVersionGroupView view) {
        double parsedScore = Double.parseDouble(view.score());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedScore + parsedPrincipal + parsedInterestRate;
    }
}
