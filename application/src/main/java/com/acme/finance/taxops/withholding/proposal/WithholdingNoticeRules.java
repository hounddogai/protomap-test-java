package com.acme.finance.taxops.withholding.proposal;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingNoticeRules {
    private WithholdingNoticeRules() {}

    public static WithholdingNoticeValidator defaultWithholdingNoticeValidator() {
        return new WithholdingNoticeValidator(
                new ArrayList<>(List.of(
                        new WithholdingNoticeCodePrefixRule("REF"),
                        new WithholdingNoticeRequiredSummaryRule("withholding notice needs this field"),
                        new WithholdingNoticeCodeLengthRule(32),
                        new WithholdingNoticeRequiredCodeRule("withholding notice needs a value"))));
    }
}
