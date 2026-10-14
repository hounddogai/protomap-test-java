package com.acme.finance.leasing.lease.agreement;

import java.util.ArrayList;
import java.util.List;

public final class LeaseDraftRules {
    private LeaseDraftRules() {}

    public static LeaseDraftValidator defaultLeaseDraftValidator() {
        return new LeaseDraftValidator(
                new ArrayList<>(List.of(
                        new LeaseDraftRequiredTitleRule("lease draft needs an entry"),
                        new LeaseDraftRequiredCodeRule("lease draft needs this field"),
                        new LeaseDraftRequiredPhoneRule("lease draft needs an entry"),
                        new LeaseDraftCodePrefixRule("Q"))));
    }
}
