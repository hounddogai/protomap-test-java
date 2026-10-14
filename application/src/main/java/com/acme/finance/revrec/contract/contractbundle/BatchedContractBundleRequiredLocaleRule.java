package com.acme.finance.revrec.contract.contractbundle;

import java.util.ArrayList;
import java.util.List;

public record BatchedContractBundleRequiredLocaleRule(String message) implements BatchedContractBundleRule {
    @Override
    public List<String> check(BatchedContractBundle item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
