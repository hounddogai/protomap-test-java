package com.acme.finance.fpna.headcountplan.planledger;

public record HeadcountPlanForecastVersionOffsetAdjuster(double weight) implements HeadcountPlanForecastModifier {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(HeadcountPlanForecast item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
