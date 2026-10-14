package com.acme.finance.revrec.deferral.reservation;

import java.util.List;

/** A rule a deferral exception must pass. Check returns its problems, or none. */
public interface DeferralExceptionRule {
    List<String> check(DeferralException item);
}
