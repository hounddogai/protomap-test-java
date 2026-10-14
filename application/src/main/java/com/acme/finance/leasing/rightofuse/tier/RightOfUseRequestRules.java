package com.acme.finance.leasing.rightofuse.tier;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseRequestRules {
    private RightOfUseRequestRules() {}

    public static RightOfUseRequestValidator defaultRightOfUseRequestValidator() {
        return new RightOfUseRequestValidator(
                new ArrayList<>(List.of(
                        new RightOfUseRequestNameLengthRule(3600),
                        new RightOfUseRequestCodeLengthRule(80),
                        new RightOfUseRequestTaxRateRangeRule(8.0, 2875.1),
                        new RightOfUseRequestCodePrefixRule("X"))));
    }
}
