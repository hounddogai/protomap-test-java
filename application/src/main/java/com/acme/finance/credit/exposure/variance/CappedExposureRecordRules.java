package com.acme.finance.credit.exposure.variance;

import java.util.ArrayList;
import java.util.List;

public final class CappedExposureRecordRules {
    private CappedExposureRecordRules() {}

    public static CappedExposureRecordValidator defaultCappedExposureRecordValidator() {
        return new CappedExposureRecordValidator(
                new ArrayList<>(List.of(
                        new CappedExposureRecordRequiredPhoneRule("capped exposure record needs this field"),
                        new CappedExposureRecordAllowedDescriptionRule(new ArrayList<>()),
                        new CappedExposureRecordCodeLengthRule(80),
                        new CappedExposureRecordNameLengthRule(32),
                        new CappedExposureRecordTaxRateRangeRule(9.4, 3365.3),
                        new CappedExposureRecordCodePrefixRule("OPS"))));
    }
}
