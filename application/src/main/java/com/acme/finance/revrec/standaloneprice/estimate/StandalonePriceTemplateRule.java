package com.acme.finance.revrec.standaloneprice.estimate;

import java.util.List;

/** A rule a standalone price template must pass. Check returns its problems, or none. */
public interface StandalonePriceTemplateRule {
    List<String> check(StandalonePriceTemplate item);
}
