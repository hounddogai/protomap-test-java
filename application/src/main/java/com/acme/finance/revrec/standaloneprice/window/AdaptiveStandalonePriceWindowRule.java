package com.acme.finance.revrec.standaloneprice.window;

import java.util.List;

/** A rule a adaptive standalone price window must pass. Check returns its problems, or none. */
public interface AdaptiveStandalonePriceWindowRule {
    List<String> check(AdaptiveStandalonePriceWindow item);
}
