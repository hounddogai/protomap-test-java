package com.acme.finance.taxops.taxreturn.profile;

import java.util.List;

/** A rule a strict tax return override must pass. Check returns its problems, or none. */
public interface StrictTaxReturnOverrideRule {
    List<String> check(StrictTaxReturnOverride item);
}
