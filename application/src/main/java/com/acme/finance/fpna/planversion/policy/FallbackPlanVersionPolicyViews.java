package com.acme.finance.fpna.planversion.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackPlanVersionPolicyViews {
    private FallbackPlanVersionPolicyViews() {}

    public static FallbackPlanVersionPolicyView toFallbackPlanVersionPolicyView(FallbackPlanVersionPolicy item) {
        return new FallbackPlanVersionPolicyView(
                item.getCode(),
                item.getLabel(),
                item.getSource(),
                Text.truncate(item.getSegment(), 40),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getRegion(),
                item.getLocale(),
                item.getEntityCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackPlanVersionPolicyView> toFallbackPlanVersionPolicyViews(List<FallbackPlanVersionPolicy> items) {
        List<FallbackPlanVersionPolicyView> views = new ArrayList<>();
        for (FallbackPlanVersionPolicy item : items) {
            views.add(toFallbackPlanVersionPolicyView(item));
        }
        return views;
    }

    public static double sumFallbackPlanVersionPolicyView(FallbackPlanVersionPolicyView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedPriority = Integer.parseInt(view.priority());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedWindowDays + (double) parsedPriority + parsedTaxRate;
    }
}
