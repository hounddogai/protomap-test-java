package com.acme.finance.fpna.variance.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VariancePolicyViews {
    private VariancePolicyViews() {}

    public static VariancePolicyView toVariancePolicyView(VariancePolicy item) {
        return new VariancePolicyView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 64),
                item.getPhone(),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getCostCenter(),
                item.getTimezone(),
                item.getSegment(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VariancePolicyView> toVariancePolicyViews(List<VariancePolicy> items) {
        List<VariancePolicyView> views = new ArrayList<>();
        for (VariancePolicy item : items) {
            views.add(toVariancePolicyView(item));
        }
        return views;
    }

    public static double sumVariancePolicyView(VariancePolicyView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedAmount = Double.parseDouble(view.amountText());
        double parsedRatio = Double.parseDouble(view.ratio());
        return (double) parsedBatchSize + parsedAmount + parsedRatio;
    }
}
