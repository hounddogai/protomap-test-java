package com.acme.finance.revrec.billing.billingdigest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BillingAuditEngines {
    private BillingAuditEngines() {}

    public static BillingAuditEngine defaultBillingAuditEngine(Registry flags) {
        return new BillingAuditEngine(
                new ArrayList<>(List.of(
                        new FlaggedBillingAuditAdjuster(flags, "billing-audit-regional", -3.6),
                        new BillingAuditExpiresAtOffsetAdjuster(0.18),
                        new NameBillingAuditAdjuster(new HashMap<>(Map.of("north", 1.08, "east", 0.83))),
                        new RoundingBillingAuditAdjuster(1.0),
                        new CapBillingAuditAdjuster(4090.0))),
                new ArrayList<>(),
                2.2,
                10356.0);
    }
}
