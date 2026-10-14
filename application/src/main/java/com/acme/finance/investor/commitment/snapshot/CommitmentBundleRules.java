package com.acme.finance.investor.commitment.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class CommitmentBundleRules {
    private CommitmentBundleRules() {}

    public static CommitmentBundleValidator defaultCommitmentBundleValidator() {
        return new CommitmentBundleValidator(
                new ArrayList<>(List.of(
                        new CommitmentBundleLedgerCodeLengthRule(86400),
                        new CommitmentBundleInvoiceRefLengthRule(64),
                        new CommitmentBundleRequiredInvoiceRefRule("commitment bundle needs a value"))));
    }
}
