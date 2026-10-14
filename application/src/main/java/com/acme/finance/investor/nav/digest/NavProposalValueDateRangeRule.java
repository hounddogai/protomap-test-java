package com.acme.finance.investor.nav.digest;

import java.util.ArrayList;
import java.util.List;

public record NavProposalValueDateRangeRule(int min, int max) implements NavProposalRule {
    @Override
    public List<String> check(NavProposal item) {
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
