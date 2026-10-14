package com.acme.finance.fpna.headcountplan.draft;

import java.util.ArrayList;
import java.util.List;

public record FallbackHeadcountPlanDraftCodeLengthRule(int maxLength) implements FallbackHeadcountPlanDraftRule {
    @Override
    public List<String> check(FallbackHeadcountPlanDraft item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
