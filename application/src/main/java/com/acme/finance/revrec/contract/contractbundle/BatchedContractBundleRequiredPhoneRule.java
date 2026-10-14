package com.acme.finance.revrec.contract.contractbundle;

import java.util.ArrayList;
import java.util.List;

public record BatchedContractBundleRequiredPhoneRule(String message) implements BatchedContractBundleRule {
    @Override
    public List<String> check(BatchedContractBundle item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
