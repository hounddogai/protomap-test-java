package com.acme.finance.revrec.contract.allocation;

import java.util.ArrayList;
import java.util.List;

public record FallbackContractRecordNameLengthRule(int maxLength) implements FallbackContractRecordRule {
    @Override
    public List<String> check(FallbackContractRecord item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
