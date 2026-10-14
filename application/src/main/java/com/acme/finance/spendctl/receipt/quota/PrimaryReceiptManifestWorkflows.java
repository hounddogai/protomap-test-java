package com.acme.finance.spendctl.receipt.quota;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PrimaryReceiptManifestWorkflows {
    private PrimaryReceiptManifestWorkflows() {}

    public static PrimaryReceiptManifestDesk newPrimaryReceiptManifestDesk(PrimaryReceiptManifestStore store, Clock clock, Registry flags) {
        return new PrimaryReceiptManifestDesk(
                store,
                PrimaryReceiptManifestRules.defaultPrimaryReceiptManifestValidator(),
                clock,
                new ArrayList<>(),
                PrimaryReceiptManifestEngines.defaultPrimaryReceiptManifestEngine(flags));
    }
}
