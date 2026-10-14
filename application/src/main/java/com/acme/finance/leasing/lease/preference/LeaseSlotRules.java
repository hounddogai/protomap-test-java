package com.acme.finance.leasing.lease.preference;

import java.util.ArrayList;
import java.util.List;

public final class LeaseSlotRules {
    private LeaseSlotRules() {}

    public static LeaseSlotValidator defaultLeaseSlotValidator() {
        return new LeaseSlotValidator(
                new ArrayList<>(List.of(
                        new LeaseSlotPinnedGuardRule(64),
                        new LeaseSlotChannelLengthRule(86400),
                        new LeaseSlotUpdatedAtRangeRule(32, 255))));
    }
}
