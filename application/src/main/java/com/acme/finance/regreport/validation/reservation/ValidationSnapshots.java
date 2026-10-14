package com.acme.finance.regreport.validation.reservation;

import java.util.ArrayList;

public final class ValidationSnapshots {
    private ValidationSnapshots() {}

    /** Starts a validation snapshot in status planned. */
    public static ValidationSnapshot newValidationSnapshot(String code, String title) {
        return new ValidationSnapshot(code, title, 0, "", new ArrayList<>(), ValidationSnapshotStatus.PLANNED);
    }
}
