package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PerformanceObligationPolicyViews {
    private PerformanceObligationPolicyViews() {}

    public static PerformanceObligationPolicyView toPerformanceObligationPolicyView(PerformanceObligationPolicy item) {
        return new PerformanceObligationPolicyView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                Text.truncate(item.getChecksum(), 80),
                item.getFiscalPeriod(),
                Text.truncate(item.getTitle(), 64),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getDescription(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PerformanceObligationPolicyView> toPerformanceObligationPolicyViews(List<PerformanceObligationPolicy> items) {
        List<PerformanceObligationPolicyView> views = new ArrayList<>();
        for (PerformanceObligationPolicy item : items) {
            views.add(toPerformanceObligationPolicyView(item));
        }
        return views;
    }

    public static double sumPerformanceObligationPolicyView(PerformanceObligationPolicyView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        double parsedBudget = Double.parseDouble(view.budget());
        return (double) parsedExpiresAt + parsedBudget;
    }
}
