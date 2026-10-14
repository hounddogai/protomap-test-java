package com.acme.finance.revrec.contract.review;

import java.util.ArrayList;
import java.util.List;

public record DefaultContractRequestRequiredGlAccountRule(String message) implements DefaultContractRequestRule {
    @Override
    public List<String> check(DefaultContractRequest item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
