package com.acme.finance.investor.nav.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record FallbackNavRuleFiscalPeriodLengthRule(int maxLength) implements FallbackNavRuleRule {
    @Override
    public List<String> check(FallbackNavRule item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
