package com.acme.finance.revrec.contract.quota;

import java.util.ArrayList;
import java.util.List;

public record DefaultContractGroupRequiredExternalRefRule(String message) implements DefaultContractGroupRule {
    @Override
    public List<String> check(DefaultContractGroup item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
