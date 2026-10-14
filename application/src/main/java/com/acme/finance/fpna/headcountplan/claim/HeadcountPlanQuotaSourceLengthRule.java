package com.acme.finance.fpna.headcountplan.claim;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanQuotaSourceLengthRule(int maxLength) implements HeadcountPlanQuotaRule {
    @Override
    public List<String> check(HeadcountPlanQuota item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
