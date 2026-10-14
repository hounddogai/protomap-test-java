package com.acme.finance.leasing.rightofuse.metric;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseAgreementRules {
    private RightOfUseAgreementRules() {}

    public static RightOfUseAgreementValidator defaultRightOfUseAgreementValidator() {
        return new RightOfUseAgreementValidator(
                new ArrayList<>(List.of(
                        new RightOfUseAgreementCodePrefixRule("OPS"),
                        new RightOfUseAgreementCodeLengthRule(255),
                        new RightOfUseAgreementRequiredCodeRule("right of use agreement needs a value"),
                        new RightOfUseAgreementRequiredNameRule("right of use agreement needs an entry"),
                        new RightOfUseAgreementNameLengthRule(86400),
                        new RightOfUseAgreementCapacityRangeRule(1000, 86400))));
    }
}
