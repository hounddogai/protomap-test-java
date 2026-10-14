package com.acme.finance.taxops.taxreturn.batch;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnNoticeRules {
    private TaxReturnNoticeRules() {}

    public static TaxReturnNoticeValidator defaultTaxReturnNoticeValidator() {
        return new TaxReturnNoticeValidator(
                new ArrayList<>(List.of(
                        new TaxReturnNoticeRequiredDescriptionRule("tax return notice needs a value"),
                        new TaxReturnNoticeDescriptionLengthRule(255),
                        new TaxReturnNoticeRequiredNameRule("tax return notice needs this field"),
                        new TaxReturnNoticePinnedGuardRule(86400))));
    }
}
