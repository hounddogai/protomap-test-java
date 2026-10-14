package com.acme.finance.revrec.contract.review;

import java.util.List;

/** A rule a default contract request must pass. Check returns its problems, or none. */
public interface DefaultContractRequestRule {
    List<String> check(DefaultContractRequest item);
}
