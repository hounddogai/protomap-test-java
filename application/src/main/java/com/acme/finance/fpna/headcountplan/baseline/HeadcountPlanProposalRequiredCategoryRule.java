package com.acme.finance.fpna.headcountplan.baseline;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanProposalRequiredCategoryRule(String message) implements HeadcountPlanProposalRule {
    @Override
    public List<String> check(HeadcountPlanProposal item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
