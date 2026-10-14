package com.acme.finance.credit.covenant.preference;

import java.util.List;

/** A rule a covenant override must pass. Check returns its problems, or none. */
public interface CovenantOverrideRule {
    List<String> check(CovenantOverride item);
}
