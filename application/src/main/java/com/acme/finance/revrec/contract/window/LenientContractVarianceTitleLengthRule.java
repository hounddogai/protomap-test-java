package com.acme.finance.revrec.contract.window;

import java.util.ArrayList;
import java.util.List;

public record LenientContractVarianceTitleLengthRule(int maxLength) implements LenientContractVarianceRule {
    @Override
    public List<String> check(LenientContractVariance item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
