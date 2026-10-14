package com.acme.finance.revrec.contract.bundle;

import java.util.List;

/** A rule a lenient contract bundle must pass. Check returns its problems, or none. */
public interface LenientContractBundleRule {
    List<String> check(LenientContractBundle item);
}
