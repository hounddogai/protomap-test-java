package com.acme.finance.revrec.contract.quota;

import java.util.ArrayList;
import java.util.List;

public record TieredContractQuotaLabelLengthRule(int maxLength) implements TieredContractQuotaRule {
    @Override
    public List<String> check(TieredContractQuota item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
