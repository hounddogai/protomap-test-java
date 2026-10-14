package com.acme.finance.taxops.taxlot.request;

import java.util.ArrayList;
import java.util.List;

public record TaxLotRequestScoreRangeRule(double min, double max) implements TaxLotRequestRule {
    @Override
    public List<String> check(TaxLotRequest item) {
        double value = item.getScore();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("score %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("score %s is above %s", value, max));
        }
        return problems;
    }
}
