package com.acme.finance.taxops.withholding.bundle;

import java.util.List;

/** A rule a withholding request must pass. Check returns its problems, or none. */
public interface WithholdingRequestRule {
    List<String> check(WithholdingRequest item);
}
