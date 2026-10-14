package com.acme.finance.leasing.amortization.variance;

import java.util.HashMap;

public final class AmortizationAllocations {
    private AmortizationAllocations() {}

    /** Starts a amortization allocation in status planned. */
    public static AmortizationAllocation newAmortizationAllocation(String code, String title) {
        return new AmortizationAllocation(
                code,
                title,
                0,
                false,
                0,
                0.0,
                0.0,
                new HashMap<>(),
                "",
                0,
                0.0,
                AmortizationAllocationStatus.PLANNED);
    }
}
