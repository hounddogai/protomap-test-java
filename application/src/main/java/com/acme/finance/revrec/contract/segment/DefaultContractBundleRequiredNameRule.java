package com.acme.finance.revrec.contract.segment;

import java.util.ArrayList;
import java.util.List;

public record DefaultContractBundleRequiredNameRule(String message) implements DefaultContractBundleRule {
    @Override
    public List<String> check(DefaultContractBundle item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
