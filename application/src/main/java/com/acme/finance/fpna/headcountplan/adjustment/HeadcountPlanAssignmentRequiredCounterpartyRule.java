package com.acme.finance.fpna.headcountplan.adjustment;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanAssignmentRequiredCounterpartyRule(String message) implements HeadcountPlanAssignmentRule {
    @Override
    public List<String> check(HeadcountPlanAssignment item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
