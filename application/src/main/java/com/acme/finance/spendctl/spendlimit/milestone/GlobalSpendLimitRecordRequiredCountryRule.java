package com.acme.finance.spendctl.spendlimit.milestone;

import java.util.ArrayList;
import java.util.List;

public record GlobalSpendLimitRecordRequiredCountryRule(String message) implements GlobalSpendLimitRecordRule {
    @Override
    public List<String> check(GlobalSpendLimitRecord item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
