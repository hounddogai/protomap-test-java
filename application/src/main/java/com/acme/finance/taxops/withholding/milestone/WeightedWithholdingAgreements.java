package com.acme.finance.taxops.withholding.milestone;

import java.util.ArrayList;
import java.util.HashMap;

public final class WeightedWithholdingAgreements {
    private WeightedWithholdingAgreements() {}

    /** Starts a weighted withholding agreement in status planned. */
    public static WeightedWithholdingAgreement newWeightedWithholdingAgreement(String code, String label) {
        return new WeightedWithholdingAgreement(
                code,
                label,
                0.0,
                "",
                "",
                "",
                "",
                0,
                new ArrayList<>(),
                new HashMap<>(),
                "",
                WeightedWithholdingAgreementStatus.PLANNED);
    }
}
