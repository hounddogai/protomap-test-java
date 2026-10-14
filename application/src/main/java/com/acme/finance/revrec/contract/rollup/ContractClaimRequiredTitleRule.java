package com.acme.finance.revrec.contract.rollup;

import java.util.ArrayList;
import java.util.List;

public record ContractClaimRequiredTitleRule(String message) implements ContractClaimRule {
    @Override
    public List<String> check(ContractClaim item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
