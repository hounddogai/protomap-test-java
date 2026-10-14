package com.acme.finance.revrec.contract.ledger;

import java.util.ArrayList;
import java.util.List;

public final class ContractLedgerRules {
    private ContractLedgerRules() {}

    public static ContractLedgerValidator defaultContractLedgerValidator() {
        return new ContractLedgerValidator(
                new ArrayList<>(List.of(
                        new ContractLedgerChecksumLengthRule(1000),
                        new ContractLedgerCodePrefixRule("Q"),
                        new ContractLedgerEndsAtRangeRule(120, 255))));
    }
}
