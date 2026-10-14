package com.acme.finance.spendctl.receipt.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReceiptClaimEngines {
    private ReceiptClaimEngines() {}

    public static ReceiptClaimEngine defaultReceiptClaimEngine(Registry flags) {
        return new ReceiptClaimEngine(
                new ArrayList<>(List.of(
                        new TitleReceiptClaimAdjuster(new HashMap<>(Map.of("east", 1.02))),
                        new MinimumReceiptClaimAdjuster(30.9),
                        new FlaggedReceiptClaimAdjuster(flags, "receipt-claim-legacy", -9.8),
                        new PercentReceiptClaimAdjuster(-4.4))),
                new ArrayList<>(),
                4.2,
                71949.7);
    }
}
