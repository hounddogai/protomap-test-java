package com.acme.finance.fpna.scenario.proposal;

import java.util.ArrayList;
import java.util.List;

public record ScenarioAgreementRequiredDescriptionRule(String message) implements ScenarioAgreementRule {
    @Override
    public List<String> check(ScenarioAgreement item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
