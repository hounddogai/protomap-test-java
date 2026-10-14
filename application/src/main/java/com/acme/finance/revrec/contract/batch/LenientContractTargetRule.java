package com.acme.finance.revrec.contract.batch;

import java.util.List;

/** A rule a lenient contract target must pass. Check returns its problems, or none. */
public interface LenientContractTargetRule {
    List<String> check(LenientContractTarget item);
}
