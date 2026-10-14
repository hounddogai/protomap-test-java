package com.acme.finance.revrec.contract.contractbundle;

import java.util.ArrayList;
import java.util.List;

public record BatchedContractBundlePhoneLengthRule(int maxLength) implements BatchedContractBundleRule {
    @Override
    public List<String> check(BatchedContractBundle item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
