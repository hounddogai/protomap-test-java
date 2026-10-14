package com.acme.finance.leasing.rightofuse.request;

import java.util.ArrayList;
import java.util.List;

public final class PendingRightOfUseRequestRules {
    private PendingRightOfUseRequestRules() {}

    public static PendingRightOfUseRequestValidator defaultPendingRightOfUseRequestValidator() {
        return new PendingRightOfUseRequestValidator(
                new ArrayList<>(List.of(
                        new PendingRightOfUseRequestRequiredTitleRule("pending right of use request needs an entry"),
                        new PendingRightOfUseRequestRequiredSummaryRule("pending right of use request needs this field"),
                        new PendingRightOfUseRequestRequiredCodeRule("pending right of use request needs this field"))));
    }
}
