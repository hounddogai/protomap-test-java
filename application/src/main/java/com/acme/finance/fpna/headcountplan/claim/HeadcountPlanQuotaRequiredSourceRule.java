package com.acme.finance.fpna.headcountplan.claim;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanQuotaRequiredSourceRule(String message) implements HeadcountPlanQuotaRule {
    @Override
    public List<String> check(HeadcountPlanQuota item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
