package com.acme.finance.revrec.contract.segment;

import java.util.ArrayList;
import java.util.List;

public record ContractPolicyRequiredSourceRule(String message) implements ContractPolicyRule {
    @Override
    public List<String> check(ContractPolicy item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
