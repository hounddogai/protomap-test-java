package com.acme.finance.revrec.standaloneprice.estimate;

import java.util.ArrayList;
import java.util.List;

public record DefaultStandalonePriceProposalWindowDaysRangeRule(
        int min,
        int max) implements DefaultStandalonePriceProposalRule {
    @Override
    public List<String> check(DefaultStandalonePriceProposal item) {
        int value = item.getWindowDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("window days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("window days %s is above %s", value, max));
        }
        return problems;
    }
}
