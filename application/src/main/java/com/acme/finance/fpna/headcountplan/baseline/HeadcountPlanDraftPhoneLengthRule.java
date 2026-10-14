package com.acme.finance.fpna.headcountplan.baseline;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanDraftPhoneLengthRule(int maxLength) implements HeadcountPlanDraftRule {
    @Override
    public List<String> check(HeadcountPlanDraft item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
