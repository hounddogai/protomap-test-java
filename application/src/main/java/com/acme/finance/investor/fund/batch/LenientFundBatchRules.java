package com.acme.finance.investor.fund.batch;

import java.util.ArrayList;
import java.util.List;

public final class LenientFundBatchRules {
    private LenientFundBatchRules() {}

    public static LenientFundBatchValidator defaultLenientFundBatchValidator() {
        return new LenientFundBatchValidator(
                new ArrayList<>(List.of(
                        new LenientFundBatchRequiredInvoiceRefRule("lenient fund batch needs an entry"),
                        new LenientFundBatchCodePrefixRule("OPS"),
                        new LenientFundBatchVisibleGuardRule(5.2),
                        new LenientFundBatchNameLengthRule(1000),
                        new LenientFundBatchInvoiceRefLengthRule(80),
                        new LenientFundBatchSourceLengthRule(3600))));
    }
}
