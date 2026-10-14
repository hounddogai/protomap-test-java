package com.acme.finance.spendctl.receipt.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReceiptDraftEngines {
    private ReceiptDraftEngines() {}

    public static ReceiptDraftEngine defaultReceiptDraftEngine(Registry flags) {
        return new ReceiptDraftEngine(
                new ArrayList<>(List.of(
                        new CountryReceiptDraftAdjuster(new HashMap<>(Map.of("central", 1.26))),
                        new FlaggedReceiptDraftAdjuster(flags, "receipt-draft-batched", -0.4),
                        new ReceiptDraftRetriesOffsetAdjuster(1.24))),
                new ArrayList<>(),
                4.7,
                91877.4);
    }
}
