package com.acme.finance.revrec.contract.bundle;

import java.util.ArrayList;
import java.util.List;

public record LenientContractBundleOwnerIdLengthRule(int maxLength) implements LenientContractBundleRule {
    @Override
    public List<String> check(LenientContractBundle item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
