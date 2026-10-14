package com.acme.finance.revrec.contract.score;

import java.util.List;

/** A rule a global contract summary must pass. Check returns its problems, or none. */
public interface GlobalContractSummaryRule {
    List<String> check(GlobalContractSummary item);
}
