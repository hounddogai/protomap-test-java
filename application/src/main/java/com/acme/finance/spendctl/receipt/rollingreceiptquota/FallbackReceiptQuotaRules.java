package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import java.util.ArrayList;
import java.util.List;

public final class FallbackReceiptQuotaRules {
    private FallbackReceiptQuotaRules() {}

    public static FallbackReceiptQuotaValidator defaultFallbackReceiptQuotaValidator() {
        return new FallbackReceiptQuotaValidator(
                new ArrayList<>(List.of(
                        new FallbackReceiptQuotaCodePrefixRule("X"),
                        new FallbackReceiptQuotaRequiredGlAccountRule("fallback receipt quota needs this field"),
                        new FallbackReceiptQuotaReviewerLengthRule(32),
                        new FallbackReceiptQuotaRequiredCodeRule("fallback receipt quota needs a value"),
                        new FallbackReceiptQuotaGlAccountLengthRule(32))));
    }
}
