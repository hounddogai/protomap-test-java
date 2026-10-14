package com.acme.finance.spendctl.vendorspend.bundle;

import java.util.List;

/** A rule a fallback vendor spend forecast must pass. Check returns its problems, or none. */
public interface FallbackVendorSpendForecastRule {
    List<String> check(FallbackVendorSpendForecast item);
}
