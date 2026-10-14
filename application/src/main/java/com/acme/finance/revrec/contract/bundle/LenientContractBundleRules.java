package com.acme.finance.revrec.contract.bundle;

import java.util.ArrayList;
import java.util.List;

public final class LenientContractBundleRules {
    private LenientContractBundleRules() {}

    public static LenientContractBundleValidator defaultLenientContractBundleValidator() {
        return new LenientContractBundleValidator(
                new ArrayList<>(List.of(
                        new LenientContractBundleMarginRangeRule(1.5, 430.8),
                        new LenientContractBundleLabelLengthRule(32),
                        new LenientContractBundleCodePrefixRule("REF"),
                        new LenientContractBundleRequiredCodeRule("lenient contract bundle needs a value"),
                        new LenientContractBundleOwnerIdLengthRule(16))));
    }
}
