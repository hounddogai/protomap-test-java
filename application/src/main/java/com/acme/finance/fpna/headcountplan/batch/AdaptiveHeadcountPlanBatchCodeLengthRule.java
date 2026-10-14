package com.acme.finance.fpna.headcountplan.batch;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveHeadcountPlanBatchCodeLengthRule(int maxLength) implements AdaptiveHeadcountPlanBatchRule {
    @Override
    public List<String> check(AdaptiveHeadcountPlanBatch item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
