package com.acme.finance.taxops.taxlot.group;

import java.util.ArrayList;
import java.util.List;

public final class DefaultTaxLotGroupRules {
    private DefaultTaxLotGroupRules() {}

    public static DefaultTaxLotGroupValidator defaultDefaultTaxLotGroupValidator() {
        return new DefaultTaxLotGroupValidator(
                new ArrayList<>(List.of(
                        new DefaultTaxLotGroupLabelLengthRule(16),
                        new DefaultTaxLotGroupRequiredTimezoneRule("default tax lot group needs this field"),
                        new DefaultTaxLotGroupRequiredCodeRule("default tax lot group needs an entry"),
                        new DefaultTaxLotGroupTimezoneLengthRule(16))));
    }
}
