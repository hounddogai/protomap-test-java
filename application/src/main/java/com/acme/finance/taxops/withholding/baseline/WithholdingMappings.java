package com.acme.finance.taxops.withholding.baseline;

import java.util.HashMap;

public final class WithholdingMappings {
    private WithholdingMappings() {}

    /** Starts a withholding mapping in status proposed. */
    public static WithholdingMapping newWithholdingMapping(String code, String label) {
        return new WithholdingMapping(code, label, "", new HashMap<>(), 0.0, WithholdingMappingStatus.PROPOSED);
    }
}
