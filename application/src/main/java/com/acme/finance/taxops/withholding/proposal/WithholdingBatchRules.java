package com.acme.finance.taxops.withholding.proposal;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingBatchRules {
    private WithholdingBatchRules() {}

    public static WithholdingBatchValidator defaultWithholdingBatchValidator() {
        return new WithholdingBatchValidator(
                new ArrayList<>(List.of(
                        new WithholdingBatchCodePrefixRule("X"),
                        new WithholdingBatchRequiredLabelRule("withholding batch needs a value"),
                        new WithholdingBatchInvoiceRefLengthRule(80))));
    }
}
