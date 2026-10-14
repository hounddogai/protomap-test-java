package com.acme.finance.taxops.filing.variance;

import java.util.ArrayList;

public final class FilingSummaries {
    private FilingSummaries() {}

    /** Starts a filing summary in status planned. */
    public static FilingSummary newFilingSummary(String code, String title) {
        return new FilingSummary(
                code,
                title,
                new ArrayList<>(),
                0.0,
                false,
                "",
                "",
                0.0,
                0.0,
                "",
                0.0,
                FilingSummaryStatus.PLANNED);
    }
}
