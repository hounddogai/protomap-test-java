package com.acme.finance.revrec.deferral.proposal;

import java.util.List;

/** A rule a deferral group must pass. Check returns its problems, or none. */
public interface DeferralGroupRule {
    List<String> check(DeferralGroup item);
}
