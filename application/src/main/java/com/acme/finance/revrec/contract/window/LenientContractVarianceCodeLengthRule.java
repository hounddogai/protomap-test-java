package com.acme.finance.revrec.contract.window;

import java.util.ArrayList;
import java.util.List;

public record LenientContractVarianceCodeLengthRule(int maxLength) implements LenientContractVarianceRule {
    @Override
    public List<String> check(LenientContractVariance item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
