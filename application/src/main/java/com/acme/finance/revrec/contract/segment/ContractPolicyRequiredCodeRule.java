package com.acme.finance.revrec.contract.segment;

import java.util.ArrayList;
import java.util.List;

public record ContractPolicyRequiredCodeRule(String message) implements ContractPolicyRule {
    @Override
    public List<String> check(ContractPolicy item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
