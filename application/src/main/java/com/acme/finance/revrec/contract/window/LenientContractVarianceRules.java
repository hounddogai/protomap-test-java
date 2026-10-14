package com.acme.finance.revrec.contract.window;

import java.util.ArrayList;
import java.util.List;

public final class LenientContractVarianceRules {
    private LenientContractVarianceRules() {}

    public static LenientContractVarianceValidator defaultLenientContractVarianceValidator() {
        return new LenientContractVarianceValidator(
                new ArrayList<>(List.of(
                        new LenientContractVarianceTitleLengthRule(64),
                        new LenientContractVarianceTagsLimitRule(120, new ArrayList<>()),
                        new LenientContractVarianceCodeLengthRule(32),
                        new LenientContractVarianceCodePrefixRule("ACM"))));
    }
}
