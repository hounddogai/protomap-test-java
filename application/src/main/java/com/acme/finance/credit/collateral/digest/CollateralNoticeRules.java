package com.acme.finance.credit.collateral.digest;

import java.util.ArrayList;
import java.util.List;

public final class CollateralNoticeRules {
    private CollateralNoticeRules() {}

    public static CollateralNoticeValidator defaultCollateralNoticeValidator() {
        return new CollateralNoticeValidator(
                new ArrayList<>(List.of(
                        new CollateralNoticeCodePrefixRule("X"),
                        new CollateralNoticePriorityRangeRule(16, 1000),
                        new CollateralNoticeRequiredCodeRule("collateral notice needs a value"),
                        new CollateralNoticeRequiredLabelRule("collateral notice needs an entry"))));
    }
}
