package com.acme.finance.leasing.remeasurement.claim;

import com.acme.finance.kit.text.Text;

/** A fallback remeasurement rollup. Its code is unique within a tenant. */
public final class FallbackRemeasurementRollup {
    private final String code;
    private final String name;
    private final String counterparty;
    private final double exposure;
    private final int valueDate;
    private final double taxRate;
    private final int retries;
    private final double fxRate;
    private FallbackRemeasurementRollupStatus status;

    public FallbackRemeasurementRollup(
            String code,
            String name,
            String counterparty,
            double exposure,
            int valueDate,
            double taxRate,
            int retries,
            double fxRate,
            FallbackRemeasurementRollupStatus status) {
        this.code = code;
        this.name = name;
        this.counterparty = counterparty;
        this.exposure = exposure;
        this.valueDate = valueDate;
        this.taxRate = taxRate;
        this.retries = retries;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getExposure() {
        return exposure;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getRetries() {
        return retries;
    }

    public double getFxRate() {
        return fxRate;
    }

    public FallbackRemeasurementRollupStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackRemeasurementRollupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackRemeasurementRollupStatus next) {
        switch (status) {
            case NEW -> {
                return next == FallbackRemeasurementRollupStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == FallbackRemeasurementRollupStatus.FAILED;
            }
            case DONE -> {
                return next == FallbackRemeasurementRollupStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(FallbackRemeasurementRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback remeasurement rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double netValue() {
        return Math.round(((double) retries + taxRate) * 100.0) / 100.0;
    }

    public FallbackRemeasurementRollup copy() {
        return new FallbackRemeasurementRollup(
                code,
                name,
                counterparty,
                exposure,
                valueDate,
                taxRate,
                retries,
                fxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
