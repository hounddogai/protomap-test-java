package com.acme.finance.leasing.lease.rollup;

import java.util.ArrayList;
import java.util.List;

public final class LeaseDigestRules {
    private LeaseDigestRules() {}

    public static LeaseDigestValidator defaultLeaseDigestValidator() {
        return new LeaseDigestValidator(
                new ArrayList<>(List.of(
                        new LeaseDigestRequiredChecksumRule("lease digest needs a value"),
                        new LeaseDigestSequenceRangeRule(16, 86400),
                        new LeaseDigestAllowedChannelRule(new ArrayList<>(List.of("batched"))),
                        new LeaseDigestCodePrefixRule("ACM"))));
    }
}
