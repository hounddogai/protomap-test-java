package com.acme.finance.fpna.scenario.proposal;

import java.util.ArrayList;
import java.util.List;

public record ScenarioAgreementCodeLengthRule(int maxLength) implements ScenarioAgreementRule {
    @Override
    public List<String> check(ScenarioAgreement item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
