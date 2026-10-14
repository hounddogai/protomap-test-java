package com.acme.finance.revrec.billing.billingsegment;

import java.util.List;

/** A rule a billing forecast must pass. Check returns its problems, or none. */
public interface BillingForecastRule {
    List<String> check(BillingForecast item);
}
