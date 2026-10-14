package com.acme.finance.regreport.validation.reservation;

import java.util.HashMap;

public final class ValidationBatches {
    private ValidationBatches() {}

    /** Starts a validation batch in status planned. */
    public static ValidationBatch newValidationBatch(String code, String label) {
        return new ValidationBatch(code, label, "", new HashMap<>(), "", false, 0.0, ValidationBatchStatus.PLANNED);
    }
}
