package com.acme.finance.revrec.contract.window;

import java.util.List;

/** A rule a lenient contract variance must pass. Check returns its problems, or none. */
public interface LenientContractVarianceRule {
    List<String> check(LenientContractVariance item);
}
