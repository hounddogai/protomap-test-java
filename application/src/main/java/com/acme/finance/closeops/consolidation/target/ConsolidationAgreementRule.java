package com.acme.finance.closeops.consolidation.target;

import java.util.List;

/** A rule a consolidation agreement must pass. Check returns its problems, or none. */
public interface ConsolidationAgreementRule {
    List<String> check(ConsolidationAgreement item);
}
