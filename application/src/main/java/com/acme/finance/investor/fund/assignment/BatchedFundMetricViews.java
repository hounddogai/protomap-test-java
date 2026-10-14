package com.acme.finance.investor.fund.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedFundMetricViews {
    private BatchedFundMetricViews() {}

    public static BatchedFundMetricView toBatchedFundMetricView(BatchedFundMetric item) {
        return new BatchedFundMetricView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getCategory(), 40),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getLimit()),
                Text.truncate(item.getGlAccount(), 40),
                item.getReviewer(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedFundMetricView> toBatchedFundMetricViews(List<BatchedFundMetric> items) {
        List<BatchedFundMetricView> views = new ArrayList<>();
        for (BatchedFundMetric item : items) {
            views.add(toBatchedFundMetricView(item));
        }
        return views;
    }

    public static double sumBatchedFundMetricView(BatchedFundMetricView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedLimit = Integer.parseInt(view.limitText());
        return parsedInterestRate + parsedBudget + (double) parsedLimit;
    }
}
