package com.acme.finance.regreport.validation.budget;

public final class WeightedValidationCheckpoints {
    private WeightedValidationCheckpoints() {}

    /** Starts a weighted validation checkpoint in status planned. */
    public static WeightedValidationCheckpoint newWeightedValidationCheckpoint(String code, String title) {
        return new WeightedValidationCheckpoint(code, title, 0.0, 0.0, 0, WeightedValidationCheckpointStatus.PLANNED);
    }
}
