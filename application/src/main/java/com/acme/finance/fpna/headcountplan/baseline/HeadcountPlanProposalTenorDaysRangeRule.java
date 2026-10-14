package com.acme.finance.fpna.headcountplan.baseline;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanProposalTenorDaysRangeRule(int min, int max) implements HeadcountPlanProposalRule {
    @Override
    public List<String> check(HeadcountPlanProposal item) {
        int value = item.getTenorDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("tenor days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("tenor days %s is above %s", value, max));
        }
        return problems;
    }
}
