package com.acme.finance.credit.creditline.lineplan;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineAuditEngines {
    private CreditLineAuditEngines() {}

    public static CreditLineAuditEngine defaultCreditLineAuditEngine() {
        return new CreditLineAuditEngine(
                new ArrayList<>(List.of(
                        new TieredCreditLineAuditAdjuster(
                                new ArrayList<>(List.of(1599.0, 3224.0)),
                                new ArrayList<>(List.of(1.01, 0.92))),
                        new RoundingCreditLineAuditAdjuster(0.5),
                        new PercentCreditLineAuditAdjuster(-4.0),
                        new CapCreditLineAuditAdjuster(49703.0))),
                new ArrayList<>(),
                0.3,
                65412.1);
    }
}
