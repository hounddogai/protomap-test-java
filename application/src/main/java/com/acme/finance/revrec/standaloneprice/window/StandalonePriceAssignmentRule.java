package com.acme.finance.revrec.standaloneprice.window;

import java.util.List;

/** A rule a standalone price assignment must pass. Check returns its problems, or none. */
public interface StandalonePriceAssignmentRule {
    List<String> check(StandalonePriceAssignment item);
}
