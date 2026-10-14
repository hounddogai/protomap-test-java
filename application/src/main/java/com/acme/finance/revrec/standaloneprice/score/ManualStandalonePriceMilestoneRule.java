package com.acme.finance.revrec.standaloneprice.score;

import java.util.List;

/** A rule a manual standalone price milestone must pass. Check returns its problems, or none. */
public interface ManualStandalonePriceMilestoneRule {
    List<String> check(ManualStandalonePriceMilestone item);
}
