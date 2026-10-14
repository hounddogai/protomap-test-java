package com.acme.finance.credit.exposure.threshold;

/** One step of the exposure notice calculation. */
public interface ExposureNoticeAdjuster {
    String describe();

    double adjust(ExposureNotice item, double value);
}
