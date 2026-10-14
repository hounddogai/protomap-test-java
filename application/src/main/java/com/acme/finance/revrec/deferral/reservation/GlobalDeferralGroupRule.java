package com.acme.finance.revrec.deferral.reservation;

import java.util.List;

/** A rule a global deferral group must pass. Check returns its problems, or none. */
public interface GlobalDeferralGroupRule {
    List<String> check(GlobalDeferralGroup item);
}
