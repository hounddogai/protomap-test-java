package com.acme.finance.taxops.taxlot.profile;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotProfileRules {
    private TaxLotProfileRules() {}

    public static TaxLotProfileValidator defaultTaxLotProfileValidator() {
        return new TaxLotProfileValidator(
                new ArrayList<>(List.of(
                        new TaxLotProfileExpiresAtRangeRule(120, 3600),
                        new TaxLotProfileTitleLengthRule(120),
                        new TaxLotProfileRequiredExternalRefRule("tax lot profile needs an entry"))));
    }
}
