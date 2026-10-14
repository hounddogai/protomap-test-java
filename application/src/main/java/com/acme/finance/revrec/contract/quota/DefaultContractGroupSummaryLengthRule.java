package com.acme.finance.revrec.contract.quota;

import java.util.ArrayList;
import java.util.List;

public record DefaultContractGroupSummaryLengthRule(int maxLength) implements DefaultContractGroupRule {
    @Override
    public List<String> check(DefaultContractGroup item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
