package com.acme.finance.fpna.driver.request;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDriverRequestAdjuster(double step) implements DriverRequestAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DriverRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
