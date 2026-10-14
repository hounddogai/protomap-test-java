package com.acme.finance.regreport.validation.budget;

import java.util.ArrayList;

public final class ManualValidationSlots {
    private ManualValidationSlots() {}

    /** Starts a manual validation slot in status open. */
    public static ManualValidationSlot newManualValidationSlot(String code, String title) {
        return new ManualValidationSlot(
                code,
                title,
                0.0,
                "",
                0,
                "",
                0,
                false,
                0.0,
                new ArrayList<>(),
                ManualValidationSlotStatus.OPEN);
    }
}
