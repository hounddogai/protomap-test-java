package com.acme.finance.fpna.scenario.proposal;

import java.util.ArrayList;
import java.util.List;

public record ScenarioAgreementRequiredSegmentRule(String message) implements ScenarioAgreementRule {
    @Override
    public List<String> check(ScenarioAgreement item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
