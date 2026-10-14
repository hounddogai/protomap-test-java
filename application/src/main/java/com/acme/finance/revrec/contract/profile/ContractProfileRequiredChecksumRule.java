package com.acme.finance.revrec.contract.profile;

import java.util.ArrayList;
import java.util.List;

public record ContractProfileRequiredChecksumRule(String message) implements ContractProfileRule {
    @Override
    public List<String> check(ContractProfile item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
