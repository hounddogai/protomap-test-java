package com.acme.finance.revrec.contract.score;

/** One step of the fallback contract notice calculation. */
public interface FallbackContractNoticeAdjuster {
    String describe();

    double adjust(FallbackContractNotice item, double value);
}
