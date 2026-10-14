package com.acme.finance.revrec.contract.ledger;

import java.util.List;

/** A rule a adaptive contract record must pass. Check returns its problems, or none. */
public interface AdaptiveContractRecordRule {
    List<String> check(AdaptiveContractRecord item);
}
