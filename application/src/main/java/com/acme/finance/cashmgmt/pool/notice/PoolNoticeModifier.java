package com.acme.finance.cashmgmt.pool.notice;

/** One step of the pool notice calculation. */
public interface PoolNoticeModifier {
    String describe();

    double adjust(PoolNotice item, double value);
}
