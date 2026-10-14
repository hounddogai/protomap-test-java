package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import java.util.ArrayList;
import java.util.List;

public record LegacyPolicyBreachWindowFiscalPeriodLengthRule(int maxLength) implements LegacyPolicyBreachWindowRule {
    @Override
    public List<String> check(LegacyPolicyBreachWindow item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
