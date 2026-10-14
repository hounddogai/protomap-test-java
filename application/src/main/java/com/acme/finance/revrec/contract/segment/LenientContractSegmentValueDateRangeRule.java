package com.acme.finance.revrec.contract.segment;

import java.util.ArrayList;
import java.util.List;

public record LenientContractSegmentValueDateRangeRule(int min, int max) implements LenientContractSegmentRule {
    @Override
    public List<String> check(LenientContractSegment item) {
        int value = item.getValueDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("value date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("value date %s is above %s", value, max));
        }
        return problems;
    }
}
