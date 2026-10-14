package com.acme.finance.revrec.contract.ledger;

import java.util.List;

/** A rule a primary contract request must pass. Check returns its problems, or none. */
public interface PrimaryContractRequestRule {
    List<String> check(PrimaryContractRequest item);
}
