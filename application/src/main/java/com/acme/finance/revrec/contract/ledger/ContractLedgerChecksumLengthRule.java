package com.acme.finance.revrec.contract.ledger;

import java.util.ArrayList;
import java.util.List;

public record ContractLedgerChecksumLengthRule(int maxLength) implements ContractLedgerRule {
    @Override
    public List<String> check(ContractLedger item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
