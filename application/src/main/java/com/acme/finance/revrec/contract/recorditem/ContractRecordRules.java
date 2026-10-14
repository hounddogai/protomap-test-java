package com.acme.finance.revrec.contract.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class ContractRecordRules {
    private ContractRecordRules() {}

    public static ContractRecordValidator defaultContractRecordValidator() {
        return new ContractRecordValidator(
                new ArrayList<>(List.of(
                        new ContractRecordRequiredDescriptionRule("contract record needs a value"),
                        new ContractRecordDescriptionLengthRule(3600),
                        new ContractRecordRateRangeRule(5.2, 4188.3),
                        new ContractRecordLabelLengthRule(64),
                        new ContractRecordRequiredNameRule("contract record needs an entry"))));
    }
}
