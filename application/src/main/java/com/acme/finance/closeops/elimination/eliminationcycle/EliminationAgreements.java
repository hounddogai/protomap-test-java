package com.acme.finance.closeops.elimination.eliminationcycle;

import java.util.HashMap;

public final class EliminationAgreements {
    private EliminationAgreements() {}

    /** Starts a elimination agreement in status requested. */
    public static EliminationAgreement newEliminationAgreement(String code, String title) {
        return new EliminationAgreement(code, title, "", 0, 0, new HashMap<>(), EliminationAgreementStatus.REQUESTED);
    }
}
