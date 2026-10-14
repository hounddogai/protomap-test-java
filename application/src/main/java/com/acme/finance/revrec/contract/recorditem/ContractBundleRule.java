package com.acme.finance.revrec.contract.recorditem;

import java.util.List;

/** A rule a contract bundle must pass. Check returns its problems, or none. */
public interface ContractBundleRule {
    List<String> check(ContractBundle item);
}
