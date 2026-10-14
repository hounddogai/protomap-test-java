package com.acme.finance.investor.fund.fundsnapshot;

import java.util.ArrayList;
import java.util.List;

public final class StrictFundSnapshotRules {
    private StrictFundSnapshotRules() {}

    public static StrictFundSnapshotValidator defaultStrictFundSnapshotValidator() {
        return new StrictFundSnapshotValidator(
                new ArrayList<>(List.of(
                        new StrictFundSnapshotInvoiceRefLengthRule(3600),
                        new StrictFundSnapshotTitleLengthRule(255),
                        new StrictFundSnapshotRequiredInvoiceRefRule("strict fund snapshot needs a value"),
                        new StrictFundSnapshotAllowedInvoiceRefRule(new ArrayList<>(List.of("scheduled"))),
                        new StrictFundSnapshotPriorityRangeRule(120, 3600))));
    }
}
