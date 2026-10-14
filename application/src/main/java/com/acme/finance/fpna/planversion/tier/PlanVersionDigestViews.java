package com.acme.finance.fpna.planversion.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PlanVersionDigestViews {
    private PlanVersionDigestViews() {}

    public static PlanVersionDigestView toPlanVersionDigestView(PlanVersionDigest item) {
        return new PlanVersionDigestView(
                Text.truncate(item.getCode(), 120),
                item.getTitle(),
                Integer.toString(item.getPriority()),
                Text.truncate(item.getTimezone(), 80),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.isActive()),
                Text.truncate(item.getSource(), 64),
                item.getUnit(),
                Text.truncate(item.getDescription(), 80),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PlanVersionDigestView> toPlanVersionDigestViews(List<PlanVersionDigest> items) {
        List<PlanVersionDigestView> views = new ArrayList<>();
        for (PlanVersionDigest item : items) {
            views.add(toPlanVersionDigestView(item));
        }
        return views;
    }

    public static double sumPlanVersionDigestView(PlanVersionDigestView view) {
        int parsedPriority = Integer.parseInt(view.priorityText());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return (double) parsedPriority + parsedInterestRate + (double) parsedGraceDays;
    }
}
