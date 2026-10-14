package com.acme.finance.leasing.rightofuse.userollup;

import java.util.ArrayList;
import java.util.List;

public final class GlobalRightOfUseRequestRules {
    private GlobalRightOfUseRequestRules() {}

    public static GlobalRightOfUseRequestValidator defaultGlobalRightOfUseRequestValidator() {
        return new GlobalRightOfUseRequestValidator(
                new ArrayList<>(List.of(
                        new GlobalRightOfUseRequestRequiredCodeRule("global right of use request needs an entry"),
                        new GlobalRightOfUseRequestRequiredLabelRule("global right of use request needs a value"),
                        new GlobalRightOfUseRequestCodeLengthRule(1000),
                        new GlobalRightOfUseRequestLocaleLengthRule(86400),
                        new GlobalRightOfUseRequestRequiredFiscalPeriodRule("global right of use request needs an entry"))));
    }
}
