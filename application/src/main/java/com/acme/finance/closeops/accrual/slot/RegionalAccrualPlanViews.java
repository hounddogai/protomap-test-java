package com.acme.finance.closeops.accrual.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalAccrualPlanViews {
    private RegionalAccrualPlanViews() {}

    public static RegionalAccrualPlanView toRegionalAccrualPlanView(RegionalAccrualPlan item) {
        return new RegionalAccrualPlanView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalAccrualPlanView> toRegionalAccrualPlanViews(List<RegionalAccrualPlan> items) {
        List<RegionalAccrualPlanView> views = new ArrayList<>();
        for (RegionalAccrualPlan item : items) {
            views.add(toRegionalAccrualPlanView(item));
        }
        return views;
    }

    public static double sumRegionalAccrualPlanView(RegionalAccrualPlanView view) {
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        double parsedRate = Double.parseDouble(view.rate());
        return parsedCeiling + parsedPrincipal + parsedRate;
    }
}
