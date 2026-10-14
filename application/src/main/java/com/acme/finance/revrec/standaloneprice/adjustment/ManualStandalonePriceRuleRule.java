package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.List;

/** A rule a manual standalone price rule must pass. Check returns its problems, or none. */
public interface ManualStandalonePriceRuleRule {
    List<String> check(ManualStandalonePriceRule item);
}
