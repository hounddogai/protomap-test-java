package com.acme.finance.fpna.planversion.threshold;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionNoticeLabelLengthRule(int maxLength) implements PlanVersionNoticeRule {
    @Override
    public List<String> check(PlanVersionNotice item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
