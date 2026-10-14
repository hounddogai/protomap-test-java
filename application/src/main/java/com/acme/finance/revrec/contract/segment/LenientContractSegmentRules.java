package com.acme.finance.revrec.contract.segment;

import java.util.ArrayList;
import java.util.List;

public final class LenientContractSegmentRules {
    private LenientContractSegmentRules() {}

    public static LenientContractSegmentValidator defaultLenientContractSegmentValidator() {
        return new LenientContractSegmentValidator(
                new ArrayList<>(List.of(
                        new LenientContractSegmentTitleLengthRule(16),
                        new LenientContractSegmentPinnedGuardRule(0.3),
                        new LenientContractSegmentValueDateRangeRule(32, 80),
                        new LenientContractSegmentRequiredInvoiceRefRule("lenient contract segment needs this field"),
                        new LenientContractSegmentWeightRangeRule(5.1, 4124.3),
                        new LenientContractSegmentCodePrefixRule("REF"))));
    }
}
