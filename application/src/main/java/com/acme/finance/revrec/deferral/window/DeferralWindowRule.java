package com.acme.finance.revrec.deferral.window;

import java.util.List;

/** A rule a deferral window must pass. Check returns its problems, or none. */
public interface DeferralWindowRule {
    List<String> check(DeferralWindow item);
}
