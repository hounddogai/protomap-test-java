package com.acme.finance.closeops.elimination.eliminationcycle;

import java.util.List;

/** A rule a elimination agreement must pass. Check returns its problems, or none. */
public interface EliminationAgreementRule {
    List<String> check(EliminationAgreement item);
}
