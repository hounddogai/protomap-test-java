package com.acme.finance.leasing.lease.preference;

import java.util.ArrayList;
import java.util.List;

public record LeaseRuleRequiredCounterpartyRule(String message) implements LeaseRuleRule {
    @Override
    public List<String> check(LeaseRule item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
