package com.acme.finance.taxops.withholding.estimate;

import java.util.Map;

public record LabelBatchedWithholdingEstimateAdjuster(
        Map<String, Double> factors) implements BatchedWithholdingEstimateFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(BatchedWithholdingEstimate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
