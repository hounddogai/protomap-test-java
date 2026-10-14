package com.acme.finance.revrec.standaloneprice.pricewindow;

import java.util.List;

/** A rule a capped standalone price template must pass. Check returns its problems, or none. */
public interface CappedStandalonePriceTemplateRule {
    List<String> check(CappedStandalonePriceTemplate item);
}
