package com.acme.finance.revrec.contract.rollup;

import java.util.ArrayList;
import java.util.List;

public record ContractTemplateRequiredLedgerCodeRule(String message) implements ContractTemplateRule {
    @Override
    public List<String> check(ContractTemplate item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
