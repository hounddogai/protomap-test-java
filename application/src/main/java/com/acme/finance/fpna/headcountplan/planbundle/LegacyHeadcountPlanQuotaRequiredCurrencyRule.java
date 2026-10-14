package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.ArrayList;
import java.util.List;

public record LegacyHeadcountPlanQuotaRequiredCurrencyRule(String message) implements LegacyHeadcountPlanQuotaRule {
    @Override
    public List<String> check(LegacyHeadcountPlanQuota item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
