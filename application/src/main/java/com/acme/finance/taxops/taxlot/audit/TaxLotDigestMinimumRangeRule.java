package com.acme.finance.taxops.taxlot.audit;

import java.util.ArrayList;
import java.util.List;

public record TaxLotDigestMinimumRangeRule(double min, double max) implements TaxLotDigestRule {
    @Override
    public List<String> check(TaxLotDigest item) {
        double value = item.getMinimum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("minimum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("minimum %s is above %s", value, max));
        }
        return problems;
    }
}
