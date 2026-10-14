package com.acme.finance.taxops.withholding.withholdingbundle;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingDigestRules {
    private WithholdingDigestRules() {}

    public static WithholdingDigestValidator defaultWithholdingDigestValidator() {
        return new WithholdingDigestValidator(
                new ArrayList<>(List.of(
                        new WithholdingDigestRequiredTitleRule("withholding digest needs a value"),
                        new WithholdingDigestTitleLengthRule(3600),
                        new WithholdingDigestCodeLengthRule(64),
                        new WithholdingDigestInvoiceRefLengthRule(1000))));
    }
}
