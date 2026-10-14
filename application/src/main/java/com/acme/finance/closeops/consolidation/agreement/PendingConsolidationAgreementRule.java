package com.acme.finance.closeops.consolidation.agreement;

import java.util.List;

/** A rule a pending consolidation agreement must pass. Check returns its problems, or none. */
public interface PendingConsolidationAgreementRule {
    List<String> check(PendingConsolidationAgreement item);
}
