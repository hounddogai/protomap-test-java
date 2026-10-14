package com.acme.finance.closeops.accrual.milestone;

import java.util.ArrayList;
import java.util.List;

public final class LegacyAccrualNoticeRules {
    private LegacyAccrualNoticeRules() {}

    public static LegacyAccrualNoticeValidator defaultLegacyAccrualNoticeValidator() {
        return new LegacyAccrualNoticeValidator(
                new ArrayList<>(List.of(
                        new LegacyAccrualNoticeApprovalLimitRangeRule(2.3, 4453.0),
                        new LegacyAccrualNoticeAllowedCodeRule(new ArrayList<>()),
                        new LegacyAccrualNoticeActiveGuardRule(80),
                        new LegacyAccrualNoticeLocaleLengthRule(32),
                        new LegacyAccrualNoticeFloorValueRangeRule(3.8, 1928.0),
                        new LegacyAccrualNoticeRequiredLocaleRule("legacy accrual notice needs a value"))));
    }
}
