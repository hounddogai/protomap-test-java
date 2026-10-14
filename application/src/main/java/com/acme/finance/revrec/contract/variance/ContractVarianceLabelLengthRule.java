package com.acme.finance.revrec.contract.variance;

import java.util.ArrayList;
import java.util.List;

public record ContractVarianceLabelLengthRule(int maxLength) implements ContractVarianceRule {
    @Override
    public List<String> check(ContractVariance item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
