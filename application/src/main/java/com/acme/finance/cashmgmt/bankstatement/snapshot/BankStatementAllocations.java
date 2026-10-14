package com.acme.finance.cashmgmt.bankstatement.snapshot;

import java.util.ArrayList;

public final class BankStatementAllocations {
    private BankStatementAllocations() {}

    /** Starts a bank statement allocation in status created. */
    public static BankStatementAllocation newBankStatementAllocation(String code, String name) {
        return new BankStatementAllocation(
                code,
                name,
                0,
                new ArrayList<>(),
                "",
                0.0,
                "",
                "",
                BankStatementAllocationStatus.CREATED);
    }
}
