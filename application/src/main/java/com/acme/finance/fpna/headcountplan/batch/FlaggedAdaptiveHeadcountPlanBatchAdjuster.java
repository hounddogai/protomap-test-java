package com.acme.finance.fpna.headcountplan.batch;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAdaptiveHeadcountPlanBatchAdjuster(
        Registry flags,
        String flag,
        double percent) implements AdaptiveHeadcountPlanBatchStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AdaptiveHeadcountPlanBatch item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
