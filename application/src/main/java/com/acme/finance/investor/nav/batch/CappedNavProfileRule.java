package com.acme.finance.investor.nav.batch;

import java.util.List;

/** A rule a capped nav profile must pass. Check returns its problems, or none. */
public interface CappedNavProfileRule {
    List<String> check(CappedNavProfile item);
}
