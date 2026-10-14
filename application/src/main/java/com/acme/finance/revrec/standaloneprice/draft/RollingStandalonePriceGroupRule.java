package com.acme.finance.revrec.standaloneprice.draft;

import java.util.List;

/** A rule a rolling standalone price group must pass. Check returns its problems, or none. */
public interface RollingStandalonePriceGroupRule {
    List<String> check(RollingStandalonePriceGroup item);
}
