package com.acme.finance.revrec.deferral.request;

import java.util.List;

/** A rule a deferral request must pass. Check returns its problems, or none. */
public interface DeferralRequestRule {
    List<String> check(DeferralRequest item);
}
