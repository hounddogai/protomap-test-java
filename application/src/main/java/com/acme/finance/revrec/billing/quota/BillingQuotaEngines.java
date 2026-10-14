package com.acme.finance.revrec.billing.quota;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BillingQuotaEngines {
    private BillingQuotaEngines() {}

    public static BillingQuotaEngine defaultBillingQuotaEngine(Registry flags) {
        return new BillingQuotaEngine(
                new ArrayList<>(List.of(
                        new FlaggedBillingQuotaAdjuster(flags, "billing-quota-adaptive", -5.0),
                        new BillingQuotaCreatedAtOffsetAdjuster(0.46),
                        new MinimumBillingQuotaAdjuster(31.5),
                        new TieredBillingQuotaAdjuster(
                                new ArrayList<>(List.of(857.0, 4783.0, 9212.0, 9601.0)),
                                new ArrayList<>(List.of(0.96, 0.94, 0.83, 1.04))),
                        new CapBillingQuotaAdjuster(34684.0))),
                new ArrayList<>(),
                1.0,
                93188.5);
    }
}
