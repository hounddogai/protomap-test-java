package com.acme.finance.revrec.contract.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ContractBundleRequiredCodeRule(String message) implements ContractBundleRule {
    @Override
    public List<String> check(ContractBundle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
