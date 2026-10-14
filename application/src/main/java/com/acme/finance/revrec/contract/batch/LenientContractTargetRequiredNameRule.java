package com.acme.finance.revrec.contract.batch;

import java.util.ArrayList;
import java.util.List;

public record LenientContractTargetRequiredNameRule(String message) implements LenientContractTargetRule {
    @Override
    public List<String> check(LenientContractTarget item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
