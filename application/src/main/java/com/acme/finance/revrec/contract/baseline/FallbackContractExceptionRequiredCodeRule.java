package com.acme.finance.revrec.contract.baseline;

import java.util.ArrayList;
import java.util.List;

public record FallbackContractExceptionRequiredCodeRule(String message) implements FallbackContractExceptionRule {
    @Override
    public List<String> check(FallbackContractException item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
