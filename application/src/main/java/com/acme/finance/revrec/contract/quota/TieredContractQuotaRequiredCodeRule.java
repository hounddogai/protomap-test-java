package com.acme.finance.revrec.contract.quota;

import java.util.ArrayList;
import java.util.List;

public record TieredContractQuotaRequiredCodeRule(String message) implements TieredContractQuotaRule {
    @Override
    public List<String> check(TieredContractQuota item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
