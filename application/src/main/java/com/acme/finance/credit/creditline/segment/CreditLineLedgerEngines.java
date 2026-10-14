package com.acme.finance.credit.creditline.segment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CreditLineLedgerEngines {
    private CreditLineLedgerEngines() {}

    public static CreditLineLedgerEngine defaultCreditLineLedgerEngine(Registry flags) {
        return new CreditLineLedgerEngine(
                new ArrayList<>(List.of(
                        new FlaggedCreditLineLedgerAdjuster(flags, "credit-line-ledger-legacy", 0.4),
                        new CapCreditLineLedgerAdjuster(49091.0),
                        new CreditLineLedgerExpiresAtOffsetAdjuster(1.81),
                        new NameCreditLineLedgerAdjuster(new HashMap<>(Map.of("retail", 0.9, "north", 0.84, "online", 0.98))),
                        new MinimumCreditLineLedgerAdjuster(39.7))),
                new ArrayList<>(),
                2.2,
                69116.3);
    }
}
