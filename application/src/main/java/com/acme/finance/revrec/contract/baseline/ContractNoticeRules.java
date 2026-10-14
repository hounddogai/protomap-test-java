package com.acme.finance.revrec.contract.baseline;

import java.util.ArrayList;
import java.util.List;

public final class ContractNoticeRules {
    private ContractNoticeRules() {}

    public static ContractNoticeValidator defaultContractNoticeValidator() {
        return new ContractNoticeValidator(
                new ArrayList<>(List.of(
                        new ContractNoticeAllowedNameRule(new ArrayList<>(List.of("primary", "global"))),
                        new ContractNoticeCodePrefixRule("X"),
                        new ContractNoticeRequiredNameRule("contract notice needs a value"),
                        new ContractNoticeNameLengthRule(120),
                        new ContractNoticeRequiredExternalRefRule("contract notice needs this field"),
                        new ContractNoticeCounterpartyLengthRule(64))));
    }
}
