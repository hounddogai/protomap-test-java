package com.acme.finance.credit.covenant.agreement;

import java.util.List;

/** A rule a covenant agreement must pass. Check returns its problems, or none. */
public interface CovenantAgreementRule {
    List<String> check(CovenantAgreement item);
}
