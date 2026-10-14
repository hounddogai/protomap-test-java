package com.acme.finance.credit.covenant.covenantclaim;

import java.util.List;

/** A rule a covenant exception must pass. Check returns its problems, or none. */
public interface CovenantExceptionRule {
    List<String> check(CovenantException item);
}
