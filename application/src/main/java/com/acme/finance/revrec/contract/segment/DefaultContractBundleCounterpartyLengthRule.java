package com.acme.finance.revrec.contract.segment;

import java.util.ArrayList;
import java.util.List;

public record DefaultContractBundleCounterpartyLengthRule(int maxLength) implements DefaultContractBundleRule {
    @Override
    public List<String> check(DefaultContractBundle item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
