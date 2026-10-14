package com.acme.finance.investor.capitalcall.template;

import java.util.List;

/** A rule a default capital call slot must pass. Check returns its problems, or none. */
public interface DefaultCapitalCallSlotRule {
    List<String> check(DefaultCapitalCallSlot item);
}
