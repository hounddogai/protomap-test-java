package com.acme.finance.credit.creditline.lineassignment;

import java.util.List;

/** A rule a adaptive credit line mapping must pass. Check returns its problems, or none. */
public interface AdaptiveCreditLineMappingRule {
    List<String> check(AdaptiveCreditLineMapping item);
}
