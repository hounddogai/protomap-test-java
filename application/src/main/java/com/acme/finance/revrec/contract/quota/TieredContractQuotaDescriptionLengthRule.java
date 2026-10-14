package com.acme.finance.revrec.contract.quota;

import java.util.ArrayList;
import java.util.List;

public record TieredContractQuotaDescriptionLengthRule(int maxLength) implements TieredContractQuotaRule {
    @Override
    public List<String> check(TieredContractQuota item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
