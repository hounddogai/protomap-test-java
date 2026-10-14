package com.acme.finance.taxops.withholding.manifest;

import java.util.HashMap;

public final class WithholdingAdjustments {
    private WithholdingAdjustments() {}

    /** Starts a withholding adjustment in status planned. */
    public static WithholdingAdjustment newWithholdingAdjustment(String code, String label) {
        return new WithholdingAdjustment(
                code,
                label,
                0,
                "",
                false,
                0.0,
                "",
                "",
                0.0,
                new HashMap<>(),
                WithholdingAdjustmentStatus.PLANNED);
    }
}
