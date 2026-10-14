package com.acme.finance.credit.covenant.mapping;

import java.util.List;

/** A rule a covenant request must pass. Check returns its problems, or none. */
public interface CovenantRequestRule {
    List<String> check(CovenantRequest item);
}
