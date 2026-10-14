package com.acme.finance.taxops.taxlot.plan;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotNoticeRules {
    private TaxLotNoticeRules() {}

    public static TaxLotNoticeValidator defaultTaxLotNoticeValidator() {
        return new TaxLotNoticeValidator(
                new ArrayList<>(List.of(
                        new TaxLotNoticeRequiredChannelRule("tax lot notice needs a value"),
                        new TaxLotNoticeAllowedCodeRule(new ArrayList<>(List.of("manual"))),
                        new TaxLotNoticeNameLengthRule(80),
                        new TaxLotNoticeApprovalLimitRangeRule(7.3, 4370.5),
                        new TaxLotNoticeRequiredSourceRule("tax lot notice needs an entry"),
                        new TaxLotNoticeSourceLengthRule(64))));
    }
}
