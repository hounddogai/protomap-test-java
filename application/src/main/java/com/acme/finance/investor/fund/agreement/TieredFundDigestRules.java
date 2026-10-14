package com.acme.finance.investor.fund.agreement;

import java.util.ArrayList;
import java.util.List;

public final class TieredFundDigestRules {
    private TieredFundDigestRules() {}

    public static TieredFundDigestValidator defaultTieredFundDigestValidator() {
        return new TieredFundDigestValidator(
                new ArrayList<>(List.of(
                        new TieredFundDigestCodeLengthRule(64),
                        new TieredFundDigestDescriptionLengthRule(86400),
                        new TieredFundDigestExposureRangeRule(5.6, 707.5),
                        new TieredFundDigestRequiredDescriptionRule("tiered fund digest needs this field"),
                        new TieredFundDigestApprovalLimitRangeRule(4.8, 3248.7),
                        new TieredFundDigestRequiredNameRule("tiered fund digest needs this field"))));
    }
}
