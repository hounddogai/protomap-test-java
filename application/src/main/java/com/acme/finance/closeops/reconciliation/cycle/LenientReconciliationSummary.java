package com.acme.finance.closeops.reconciliation.cycle;

import com.acme.finance.kit.text.Text;

/** The record of a lenient reconciliation summary and its current status. */
public final class LenientReconciliationSummary {
    private String code;
    private final String label;
    private double exposure;
    private final int retries;
    private int expiresAt;
    private final boolean active;
    private final int graceDays;
    private final double principal;
    private LenientReconciliationSummaryStatus status;

    public LenientReconciliationSummary(
            String code,
            String label,
            double exposure,
            int retries,
            int expiresAt,
            boolean active,
            int graceDays,
            double principal,
            LenientReconciliationSummaryStatus status) {
        this.code = code;
        this.label = label;
        this.exposure = exposure;
        this.retries = retries;
        this.expiresAt = expiresAt;
        this.active = active;
        this.graceDays = graceDays;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public int getRetries() {
        return retries;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public boolean isActive() {
        return active;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getPrincipal() {
        return principal;
    }

    public LenientReconciliationSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(LenientReconciliationSummaryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LenientReconciliationSummaryStatus next) {
        switch (status) {
            case CREATED -> {
                return next == LenientReconciliationSummaryStatus.VALIDATED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == LenientReconciliationSummaryStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(LenientReconciliationSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient reconciliation summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveLoad() {
        return Math.round((double) graceDays * (double) retries * 100.0) / 100.0;
    }

    public LenientReconciliationSummary copy() {
        return new LenientReconciliationSummary(
                code,
                label,
                exposure,
                retries,
                expiresAt,
                active,
                graceDays,
                principal,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
