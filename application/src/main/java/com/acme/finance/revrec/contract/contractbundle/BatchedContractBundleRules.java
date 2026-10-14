package com.acme.finance.revrec.contract.contractbundle;

import java.util.ArrayList;
import java.util.List;

public final class BatchedContractBundleRules {
    private BatchedContractBundleRules() {}

    public static BatchedContractBundleValidator defaultBatchedContractBundleValidator() {
        return new BatchedContractBundleValidator(
                new ArrayList<>(List.of(
                        new BatchedContractBundleRequiredLocaleRule("batched contract bundle needs a value"),
                        new BatchedContractBundleCodeLengthRule(255),
                        new BatchedContractBundleRequiredNameRule("batched contract bundle needs a value"),
                        new BatchedContractBundlePhoneLengthRule(120),
                        new BatchedContractBundleRequiredPhoneRule("batched contract bundle needs an entry"))));
    }
}
