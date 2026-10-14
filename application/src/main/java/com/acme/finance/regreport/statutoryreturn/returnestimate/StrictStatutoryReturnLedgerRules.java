package com.acme.finance.regreport.statutoryreturn.returnestimate;

import java.util.ArrayList;
import java.util.List;

public final class StrictStatutoryReturnLedgerRules {
    private StrictStatutoryReturnLedgerRules() {}

    public static StrictStatutoryReturnLedgerValidator defaultStrictStatutoryReturnLedgerValidator() {
        return new StrictStatutoryReturnLedgerValidator(
                new ArrayList<>(List.of(
                        new StrictStatutoryReturnLedgerRequiredTitleRule("strict statutory return ledger needs an entry"),
                        new StrictStatutoryReturnLedgerRequiredCodeRule("strict statutory return ledger needs this field"),
                        new StrictStatutoryReturnLedgerCodePrefixRule("OPS"),
                        new StrictStatutoryReturnLedgerRequiredCostCenterRule("strict statutory return ledger needs this field"),
                        new StrictStatutoryReturnLedgerBatchSizeRangeRule(16, 80))));
    }
}
