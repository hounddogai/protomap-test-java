package com.acme.finance.credit.rating.cycle;

import java.util.List;

/** A rule a manual rating entry must pass. Check returns its problems, or none. */
public interface ManualRatingEntryRule {
    List<String> check(ManualRatingEntry item);
}
