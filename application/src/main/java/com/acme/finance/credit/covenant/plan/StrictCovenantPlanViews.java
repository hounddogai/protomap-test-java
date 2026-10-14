package com.acme.finance.credit.covenant.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictCovenantPlanViews {
    private StrictCovenantPlanViews() {}

    public static StrictCovenantPlanView toStrictCovenantPlanView(StrictCovenantPlan item) {
        return new StrictCovenantPlanView(
                item.getCode(),
                item.getName(),
                item.getOwnerId(),
                Text.truncate(item.getLedgerCode(), 80),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictCovenantPlanView> toStrictCovenantPlanViews(List<StrictCovenantPlan> items) {
        List<StrictCovenantPlanView> views = new ArrayList<>();
        for (StrictCovenantPlan item : items) {
            views.add(toStrictCovenantPlanView(item));
        }
        return views;
    }

    public static double sumStrictCovenantPlanView(StrictCovenantPlanView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        return parsedPrincipal;
    }
}
