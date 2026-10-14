package com.acme.finance.spendctl.receipt.agreement;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptCheckpointRules {
    private ReceiptCheckpointRules() {}

    public static ReceiptCheckpointValidator defaultReceiptCheckpointValidator() {
        return new ReceiptCheckpointValidator(
                new ArrayList<>(List.of(
                        new ReceiptCheckpointRequiredTitleRule("receipt checkpoint needs a value"),
                        new ReceiptCheckpointAllowedCodeRule(new ArrayList<>(List.of("regional", "seasonal"))),
                        new ReceiptCheckpointCodePrefixRule("OPS"),
                        new ReceiptCheckpointArchivedGuardRule(7.8))));
    }
}
