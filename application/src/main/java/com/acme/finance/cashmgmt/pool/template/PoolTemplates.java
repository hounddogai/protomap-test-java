package com.acme.finance.cashmgmt.pool.template;

public final class PoolTemplates {
    private PoolTemplates() {}

    /** Starts a pool template in status proposed. */
    public static PoolTemplate newPoolTemplate(String code, String label) {
        return new PoolTemplate(code, label, "", 0.0, 0, PoolTemplateStatus.PROPOSED);
    }
}
