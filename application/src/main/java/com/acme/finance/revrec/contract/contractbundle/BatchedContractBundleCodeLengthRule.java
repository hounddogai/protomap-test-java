package com.acme.finance.revrec.contract.contractbundle;

import java.util.ArrayList;
import java.util.List;

public record BatchedContractBundleCodeLengthRule(int maxLength) implements BatchedContractBundleRule {
    @Override
    public List<String> check(BatchedContractBundle item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
