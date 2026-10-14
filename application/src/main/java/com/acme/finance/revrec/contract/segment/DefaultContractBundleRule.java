package com.acme.finance.revrec.contract.segment;

import java.util.List;

/** A rule a default contract bundle must pass. Check returns its problems, or none. */
public interface DefaultContractBundleRule {
    List<String> check(DefaultContractBundle item);
}
