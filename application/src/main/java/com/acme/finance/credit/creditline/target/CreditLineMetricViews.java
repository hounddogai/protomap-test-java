package com.acme.finance.credit.creditline.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CreditLineMetricViews {
    private CreditLineMetricViews() {}

    public static CreditLineMetricView toCreditLineMetricView(CreditLineMetric item) {
        return new CreditLineMetricView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getLedgerCode(), 40),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CreditLineMetricView> toCreditLineMetricViews(List<CreditLineMetric> items) {
        List<CreditLineMetricView> views = new ArrayList<>();
        for (CreditLineMetric item : items) {
            views.add(toCreditLineMetricView(item));
        }
        return views;
    }

    public static double sumCreditLineMetricView(CreditLineMetricView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedBudget = Double.parseDouble(view.budgetText());
        return (double) parsedEndsAt + parsedFxRate + parsedBudget;
    }
}
