package com.acme.finance.leasing.lease.preference;

import java.util.ArrayList;
import java.util.List;

public final class LeaseReservationRules {
    private LeaseReservationRules() {}

    public static LeaseReservationValidator defaultLeaseReservationValidator() {
        return new LeaseReservationValidator(
                new ArrayList<>(List.of(
                        new LeaseReservationDiscountRangeRule(9.7, 4100.4),
                        new LeaseReservationApprovalLimitRangeRule(1.3, 1641.5),
                        new LeaseReservationRequiredCodeRule("lease reservation needs this field"))));
    }
}
