package com.acme.finance.revrec.contract.quota;

import java.util.ArrayList;
import java.util.List;

public record TieredContractQuotaRequiredLabelRule(String message) implements TieredContractQuotaRule {
    @Override
    public List<String> check(TieredContractQuota item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
