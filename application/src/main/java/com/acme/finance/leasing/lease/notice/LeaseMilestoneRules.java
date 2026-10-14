package com.acme.finance.leasing.lease.notice;

import java.util.ArrayList;
import java.util.List;

public final class LeaseMilestoneRules {
    private LeaseMilestoneRules() {}

    public static LeaseMilestoneValidator defaultLeaseMilestoneValidator() {
        return new LeaseMilestoneValidator(
                new ArrayList<>(List.of(
                        new LeaseMilestoneRequiredLabelRule("lease milestone needs an entry"),
                        new LeaseMilestoneExternalRefLengthRule(32),
                        new LeaseMilestoneCodePrefixRule("X"),
                        new LeaseMilestoneRequiredExternalRefRule("lease milestone needs a value"),
                        new LeaseMilestoneCodeLengthRule(16))));
    }
}
