package com.acme.finance.taxops.taxlot.plan;

import java.util.ArrayList;

public final class StrictTaxLotAgreements {
    private StrictTaxLotAgreements() {}

    /** Starts a strict tax lot agreement in status open. */
    public static StrictTaxLotAgreement newStrictTaxLotAgreement(String code, String title) {
        return new StrictTaxLotAgreement(
                code,
                title,
                "",
                "",
                0.0,
                new ArrayList<>(),
                "",
                0,
                "",
                "",
                0,
                StrictTaxLotAgreementStatus.OPEN);
    }
}
