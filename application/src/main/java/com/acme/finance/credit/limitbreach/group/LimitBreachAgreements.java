package com.acme.finance.credit.limitbreach.group;

public final class LimitBreachAgreements {
    private LimitBreachAgreements() {}

    /** Starts a limit breach agreement in status planned. */
    public static LimitBreachAgreement newLimitBreachAgreement(String code, String name) {
        return new LimitBreachAgreement(code, name, 0.0, 0.0, "", 0, 0, 0, "", "", LimitBreachAgreementStatus.PLANNED);
    }
}
