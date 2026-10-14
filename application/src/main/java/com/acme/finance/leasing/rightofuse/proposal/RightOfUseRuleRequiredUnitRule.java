package com.acme.finance.leasing.rightofuse.proposal;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseRuleRequiredUnitRule(String message) implements RightOfUseRuleRule {
    @Override
    public List<String> check(RightOfUseRule item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
