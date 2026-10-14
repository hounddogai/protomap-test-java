package com.acme.finance.revrec.contract.segment;

import java.util.ArrayList;
import java.util.List;

public record ContractPolicySourceLengthRule(int maxLength) implements ContractPolicyRule {
    @Override
    public List<String> check(ContractPolicy item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
