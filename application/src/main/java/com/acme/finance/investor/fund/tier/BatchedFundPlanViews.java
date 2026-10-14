package com.acme.finance.investor.fund.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedFundPlanViews {
    private BatchedFundPlanViews() {}

    public static BatchedFundPlanView toBatchedFundPlanView(BatchedFundPlan item) {
        return new BatchedFundPlanView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedFundPlanView> toBatchedFundPlanViews(List<BatchedFundPlan> items) {
        List<BatchedFundPlanView> views = new ArrayList<>();
        for (BatchedFundPlan item : items) {
            views.add(toBatchedFundPlanView(item));
        }
        return views;
    }

    public static double sumBatchedFundPlanView(BatchedFundPlanView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return parsedBudget + (double) parsedValueDate + parsedFxRate;
    }
}
