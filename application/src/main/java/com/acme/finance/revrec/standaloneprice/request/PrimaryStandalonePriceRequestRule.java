package com.acme.finance.revrec.standaloneprice.request;

import java.util.List;

/** A rule a primary standalone price request must pass. Check returns its problems, or none. */
public interface PrimaryStandalonePriceRequestRule {
    List<String> check(PrimaryStandalonePriceRequest item);
}
