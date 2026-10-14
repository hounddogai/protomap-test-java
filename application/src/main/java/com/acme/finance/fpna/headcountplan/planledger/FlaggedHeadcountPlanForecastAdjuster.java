package com.acme.finance.fpna.headcountplan.planledger;

import com.acme.finance.kit.flags.Registry;

public record FlaggedHeadcountPlanForecastAdjuster(
        Registry flags,
        String flag,
        double percent) implements HeadcountPlanForecastModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(HeadcountPlanForecast item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
