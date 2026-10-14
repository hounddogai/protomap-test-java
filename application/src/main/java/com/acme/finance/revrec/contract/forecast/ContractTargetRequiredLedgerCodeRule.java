package com.acme.finance.revrec.contract.forecast;

import java.util.ArrayList;
import java.util.List;

public record ContractTargetRequiredLedgerCodeRule(String message) implements ContractTargetRule {
    @Override
    public List<String> check(ContractTarget item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
