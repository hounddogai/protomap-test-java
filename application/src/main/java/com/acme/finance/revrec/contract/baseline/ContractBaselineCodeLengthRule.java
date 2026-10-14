package com.acme.finance.revrec.contract.baseline;

import java.util.ArrayList;
import java.util.List;

public record ContractBaselineCodeLengthRule(int maxLength) implements ContractBaselineRule {
    @Override
    public List<String> check(ContractBaseline item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
