package com.acme.finance.leasing.rightofuse.tier;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseEntryRequiredFiscalPeriodRule(String message) implements RightOfUseEntryRule {
    @Override
    public List<String> check(RightOfUseEntry item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
