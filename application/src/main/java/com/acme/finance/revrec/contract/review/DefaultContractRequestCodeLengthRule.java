package com.acme.finance.revrec.contract.review;

import java.util.ArrayList;
import java.util.List;

public record DefaultContractRequestCodeLengthRule(int maxLength) implements DefaultContractRequestRule {
    @Override
    public List<String> check(DefaultContractRequest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
