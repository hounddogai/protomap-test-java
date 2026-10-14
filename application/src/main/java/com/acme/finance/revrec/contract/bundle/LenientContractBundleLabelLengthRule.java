package com.acme.finance.revrec.contract.bundle;

import java.util.ArrayList;
import java.util.List;

public record LenientContractBundleLabelLengthRule(int maxLength) implements LenientContractBundleRule {
    @Override
    public List<String> check(LenientContractBundle item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
