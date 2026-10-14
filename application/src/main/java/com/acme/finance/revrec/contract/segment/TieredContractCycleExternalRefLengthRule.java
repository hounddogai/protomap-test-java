package com.acme.finance.revrec.contract.segment;

import java.util.ArrayList;
import java.util.List;

public record TieredContractCycleExternalRefLengthRule(int maxLength) implements TieredContractCycleRule {
    @Override
    public List<String> check(TieredContractCycle item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
