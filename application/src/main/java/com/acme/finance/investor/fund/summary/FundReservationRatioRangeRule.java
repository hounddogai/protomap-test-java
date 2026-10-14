package com.acme.finance.investor.fund.summary;

import java.util.ArrayList;
import java.util.List;

public record FundReservationRatioRangeRule(double min, double max) implements FundReservationRule {
    @Override
    public List<String> check(FundReservation item) {
        double value = item.getRatio();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ratio %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ratio %s is above %s", value, max));
        }
        return problems;
    }
}
