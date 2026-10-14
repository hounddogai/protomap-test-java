package com.acme.finance.taxops.withholding.estimate;

import java.util.List;

/** A rule a withholding draft must pass. Check returns its problems, or none. */
public interface WithholdingDraftRule {
    List<String> check(WithholdingDraft item);
}
