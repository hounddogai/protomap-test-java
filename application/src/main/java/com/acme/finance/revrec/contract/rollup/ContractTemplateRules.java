package com.acme.finance.revrec.contract.rollup;

import java.util.ArrayList;
import java.util.List;

public final class ContractTemplateRules {
    private ContractTemplateRules() {}

    public static ContractTemplateValidator defaultContractTemplateValidator() {
        return new ContractTemplateValidator(
                new ArrayList<>(List.of(
                        new ContractTemplateRequiredLedgerCodeRule("contract template needs this field"),
                        new ContractTemplateCodePrefixRule("OPS"),
                        new ContractTemplateLabelLengthRule(1000),
                        new ContractTemplateRequiredLabelRule("contract template needs this field"),
                        new ContractTemplateRequiredCodeRule("contract template needs an entry"))));
    }
}
