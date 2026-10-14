package com.acme.finance.revrec.contract.baseline;

import java.util.List;

/** A rule a contract baseline must pass. Check returns its problems, or none. */
public interface ContractBaselineRule {
    List<String> check(ContractBaseline item);
}
