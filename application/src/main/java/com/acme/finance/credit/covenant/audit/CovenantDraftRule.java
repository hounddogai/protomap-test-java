package com.acme.finance.credit.covenant.audit;

import java.util.List;

/** A rule a covenant draft must pass. Check returns its problems, or none. */
public interface CovenantDraftRule {
    List<String> check(CovenantDraft item);
}
