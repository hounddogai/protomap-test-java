package com.acme.finance.revrec.contract.segment;

import java.util.ArrayList;
import java.util.List;

public final class DefaultContractBundleRules {
    private DefaultContractBundleRules() {}

    public static DefaultContractBundleValidator defaultDefaultContractBundleValidator() {
        return new DefaultContractBundleValidator(
                new ArrayList<>(List.of(
                        new DefaultContractBundleCounterpartyLengthRule(80),
                        new DefaultContractBundleEndsAtRangeRule(120, 255),
                        new DefaultContractBundleRequiredCodeRule("default contract bundle needs this field"),
                        new DefaultContractBundleRequiredNameRule("default contract bundle needs an entry"))));
    }
}
