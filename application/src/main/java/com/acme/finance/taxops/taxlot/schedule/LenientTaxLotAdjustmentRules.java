package com.acme.finance.taxops.taxlot.schedule;

import java.util.ArrayList;
import java.util.List;

public final class LenientTaxLotAdjustmentRules {
    private LenientTaxLotAdjustmentRules() {}

    public static LenientTaxLotAdjustmentValidator defaultLenientTaxLotAdjustmentValidator() {
        return new LenientTaxLotAdjustmentValidator(
                new ArrayList<>(List.of(
                        new LenientTaxLotAdjustmentDiscountRangeRule(6.9, 4121.6),
                        new LenientTaxLotAdjustmentLedgerCodeLengthRule(32),
                        new LenientTaxLotAdjustmentCodeLengthRule(86400),
                        new LenientTaxLotAdjustmentCodePrefixRule("ACM"))));
    }
}
