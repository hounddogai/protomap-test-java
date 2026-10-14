package com.acme.finance.credit.creditline.checkpoint;

import java.util.ArrayList;

public final class CreditLineAllocations {
    private CreditLineAllocations() {}

    /** Starts a credit line allocation in status draft. */
    public static CreditLineAllocation newCreditLineAllocation(String code, String name) {
        return new CreditLineAllocation(
                code,
                name,
                0,
                0,
                false,
                "",
                0.0,
                "",
                new ArrayList<>(),
                "",
                "",
                CreditLineAllocationStatus.DRAFT);
    }
}
