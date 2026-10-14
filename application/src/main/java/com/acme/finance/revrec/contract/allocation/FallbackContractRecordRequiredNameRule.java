package com.acme.finance.revrec.contract.allocation;

import java.util.ArrayList;
import java.util.List;

public record FallbackContractRecordRequiredNameRule(String message) implements FallbackContractRecordRule {
    @Override
    public List<String> check(FallbackContractRecord item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
