package com.acme.finance.spendctl.receipt.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledReceiptAgreementEngines {
    private ScheduledReceiptAgreementEngines() {}

    public static ScheduledReceiptAgreementEngine defaultScheduledReceiptAgreementEngine(Registry flags) {
        return new ScheduledReceiptAgreementEngine(
                new ArrayList<>(List.of(
                        new MinimumScheduledReceiptAgreementAdjuster(15.9),
                        new CapScheduledReceiptAgreementAdjuster(32041.0),
                        new NameScheduledReceiptAgreementAdjuster(new HashMap<>(Map.of("west", 0.8))),
                        new PercentScheduledReceiptAgreementAdjuster(17.8),
                        new FlaggedScheduledReceiptAgreementAdjuster(flags, "scheduled-receipt-agreement-default", -0.4))),
                new ArrayList<>(),
                3.7,
                58269.7);
    }
}
