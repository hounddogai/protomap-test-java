package com.acme.finance.revrec.contract.review;

import java.util.ArrayList;
import java.util.List;

public record DefaultContractRequestGlAccountLengthRule(int maxLength) implements DefaultContractRequestRule {
    @Override
    public List<String> check(DefaultContractRequest item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
