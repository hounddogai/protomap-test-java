package com.acme.finance.revrec.contract.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ContractQuotaRequiredCodeRule(String message) implements ContractQuotaRule {
    @Override
    public List<String> check(ContractQuota item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
