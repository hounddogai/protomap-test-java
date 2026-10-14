package com.acme.finance.closeops.accrual.digest;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledAccrualDigestRules {
    private ScheduledAccrualDigestRules() {}

    public static ScheduledAccrualDigestValidator defaultScheduledAccrualDigestValidator() {
        return new ScheduledAccrualDigestValidator(
                new ArrayList<>(List.of(
                        new ScheduledAccrualDigestRequiredLedgerCodeRule("scheduled accrual digest needs a value"),
                        new ScheduledAccrualDigestRequiredLabelRule("scheduled accrual digest needs an entry"),
                        new ScheduledAccrualDigestQuantityRangeRule(32, 3600))));
    }
}
