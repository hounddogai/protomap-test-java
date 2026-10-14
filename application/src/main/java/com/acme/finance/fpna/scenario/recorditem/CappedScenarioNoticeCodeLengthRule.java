package com.acme.finance.fpna.scenario.recorditem;

import java.util.ArrayList;
import java.util.List;

public record CappedScenarioNoticeCodeLengthRule(int maxLength) implements CappedScenarioNoticeRule {
    @Override
    public List<String> check(CappedScenarioNotice item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
