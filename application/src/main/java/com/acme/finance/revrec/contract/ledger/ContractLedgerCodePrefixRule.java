package com.acme.finance.revrec.contract.ledger;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ContractLedgerCodePrefixRule(String prefix) implements ContractLedgerRule {
    @Override
    public List<String> check(ContractLedger item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
