package com.acme.finance.revrec.contract.bundle;

import java.util.ArrayList;
import java.util.List;

public record LenientContractBundleRequiredCodeRule(String message) implements LenientContractBundleRule {
    @Override
    public List<String> check(LenientContractBundle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
