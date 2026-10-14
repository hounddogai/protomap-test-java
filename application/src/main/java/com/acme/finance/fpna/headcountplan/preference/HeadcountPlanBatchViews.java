package com.acme.finance.fpna.headcountplan.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class HeadcountPlanBatchViews {
    private HeadcountPlanBatchViews() {}

    public static HeadcountPlanBatchView toHeadcountPlanBatchView(HeadcountPlanBatch item) {
        return new HeadcountPlanBatchView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getWindowDays()),
                Text.truncate(item.getNotes(), 80),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<HeadcountPlanBatchView> toHeadcountPlanBatchViews(List<HeadcountPlanBatch> items) {
        List<HeadcountPlanBatchView> views = new ArrayList<>();
        for (HeadcountPlanBatch item : items) {
            views.add(toHeadcountPlanBatchView(item));
        }
        return views;
    }

    public static double sumHeadcountPlanBatchView(HeadcountPlanBatchView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedRetries = Integer.parseInt(view.retries());
        return parsedTaxRate + (double) parsedWindowDays + (double) parsedRetries;
    }
}
