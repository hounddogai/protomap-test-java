package com.acme.finance.credit.covenant.agreement;

import java.util.List;

/** A rule a fallback covenant record must pass. Check returns its problems, or none. */
public interface FallbackCovenantRecordRule {
    List<String> check(FallbackCovenantRecord item);
}
