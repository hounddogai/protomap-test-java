package com.acme.finance.investor.fund.recorditem;

public record FundScheduleSequenceOffsetAdjuster(double weight) implements FundScheduleFactor {
    @Override
    public String describe() {
        return String.format("plus sequence times %s", weight);
    }

    @Override
    public double adjust(FundSchedule item, double value) {
        return value + (double) item.getSequence() * weight;
    }
}
