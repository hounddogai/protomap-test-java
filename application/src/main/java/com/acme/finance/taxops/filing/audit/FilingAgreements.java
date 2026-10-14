package com.acme.finance.taxops.filing.audit;

import java.util.ArrayList;

public final class FilingAgreements {
    private FilingAgreements() {}

    /** Starts a filing agreement in status new. */
    public static FilingAgreement newFilingAgreement(String code, String label) {
        return new FilingAgreement(code, label, new ArrayList<>(), false, 0.0, false, FilingAgreementStatus.NEW);
    }
}
