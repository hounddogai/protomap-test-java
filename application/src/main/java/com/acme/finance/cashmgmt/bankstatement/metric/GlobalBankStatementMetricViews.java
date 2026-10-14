package com.acme.finance.cashmgmt.bankstatement.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalBankStatementMetricViews {
    private GlobalBankStatementMetricViews() {}

    public static GlobalBankStatementMetricView toGlobalBankStatementMetricView(GlobalBankStatementMetric item) {
        return new GlobalBankStatementMetricView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getReviewer(),
                Integer.toString(item.getDurationMinutes()),
                Text.truncate(item.getUnit(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalBankStatementMetricView> toGlobalBankStatementMetricViews(List<GlobalBankStatementMetric> items) {
        List<GlobalBankStatementMetricView> views = new ArrayList<>();
        for (GlobalBankStatementMetric item : items) {
            views.add(toGlobalBankStatementMetricView(item));
        }
        return views;
    }

    public static double sumGlobalBankStatementMetricView(GlobalBankStatementMetricView view) {
        double parsedBudget = Double.parseDouble(view.budgetText());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return parsedBudget + (double) parsedDurationMinutes;
    }
}
