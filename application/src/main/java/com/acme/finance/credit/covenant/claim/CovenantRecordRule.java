package com.acme.finance.credit.covenant.claim;

import java.util.List;

/** A rule a covenant record must pass. Check returns its problems, or none. */
public interface CovenantRecordRule {
    List<String> check(CovenantRecord item);
}
