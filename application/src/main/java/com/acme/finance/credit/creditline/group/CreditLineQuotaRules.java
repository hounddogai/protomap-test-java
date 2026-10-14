package com.acme.finance.credit.creditline.group;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineQuotaRules {
    private CreditLineQuotaRules() {}

    public static CreditLineQuotaValidator defaultCreditLineQuotaValidator() {
        return new CreditLineQuotaValidator(
                new ArrayList<>(List.of(
                        new CreditLineQuotaCodePrefixRule("OPS"),
                        new CreditLineQuotaRequiredCodeRule("credit line quota needs a value"),
                        new CreditLineQuotaRequiredTitleRule("credit line quota needs a value"))));
    }
}
