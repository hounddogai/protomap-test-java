package com.acme.finance.fpna.driver.tier;

import java.util.ArrayList;
import java.util.List;

public record PendingDriverRuleRequiredChecksumRule(String message) implements PendingDriverRuleRule {
    @Override
    public List<String> check(PendingDriverRule item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
