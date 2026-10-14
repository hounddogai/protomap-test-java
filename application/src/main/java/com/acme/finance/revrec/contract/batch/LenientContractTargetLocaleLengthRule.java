package com.acme.finance.revrec.contract.batch;

import java.util.ArrayList;
import java.util.List;

public record LenientContractTargetLocaleLengthRule(int maxLength) implements LenientContractTargetRule {
    @Override
    public List<String> check(LenientContractTarget item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
