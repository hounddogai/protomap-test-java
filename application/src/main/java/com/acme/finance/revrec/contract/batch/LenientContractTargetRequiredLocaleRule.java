package com.acme.finance.revrec.contract.batch;

import java.util.ArrayList;
import java.util.List;

public record LenientContractTargetRequiredLocaleRule(String message) implements LenientContractTargetRule {
    @Override
    public List<String> check(LenientContractTarget item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
