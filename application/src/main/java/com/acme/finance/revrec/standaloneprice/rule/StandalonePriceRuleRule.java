package com.acme.finance.revrec.standaloneprice.rule;

import java.util.List;

/** A rule a standalone price rule must pass. Check returns its problems, or none. */
public interface StandalonePriceRuleRule {
    List<String> check(StandalonePriceRule item);
}
