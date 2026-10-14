package com.acme.finance.regreport.filing.variance;

import java.util.ArrayList;
import java.util.List;

public record FilingPolicyRequiredCounterpartyRule(String message) implements FilingPolicyRule {
    @Override
    public List<String> check(FilingPolicy item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
