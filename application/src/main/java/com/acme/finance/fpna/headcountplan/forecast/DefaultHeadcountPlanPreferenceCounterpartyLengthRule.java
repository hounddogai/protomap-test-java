package com.acme.finance.fpna.headcountplan.forecast;

import java.util.ArrayList;
import java.util.List;

public record DefaultHeadcountPlanPreferenceCounterpartyLengthRule(
        int maxLength) implements DefaultHeadcountPlanPreferenceRule {
    @Override
    public List<String> check(DefaultHeadcountPlanPreference item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
