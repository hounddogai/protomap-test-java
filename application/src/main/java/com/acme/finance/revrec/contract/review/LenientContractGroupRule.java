package com.acme.finance.revrec.contract.review;

import java.util.List;

/** A rule a lenient contract group must pass. Check returns its problems, or none. */
public interface LenientContractGroupRule {
    List<String> check(LenientContractGroup item);
}
