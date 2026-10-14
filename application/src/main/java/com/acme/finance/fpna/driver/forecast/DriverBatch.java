package com.acme.finance.fpna.driver.forecast;

import com.acme.finance.kit.text.Text;

/** One driver batch, with what the planners need to act on it. */
public final class DriverBatch {
    private final String code;
    private final String title;
    private final int retries;
    private final String unit;
    private final double fxRate;
    private DriverBatchStatus status;

    public DriverBatch(String code, String title, int retries, String unit, double fxRate, DriverBatchStatus status) {
        this.code = code;
        this.title = title;
        this.retries = retries;
        this.unit = unit;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getRetries() {
        return retries;
    }

    public String getUnit() {
        return unit;
    }

    public double getFxRate() {
        return fxRate;
    }

    public DriverBatchStatus getStatus() {
        return status;
    }

    public void setStatus(DriverBatchStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DriverBatchStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == DriverBatchStatus.REJECTED || next == DriverBatchStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == DriverBatchStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(DriverBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double adjustedValue() {
        return Math.round(((double) retries + fxRate) * 100.0) / 100.0;
    }

    public DriverBatch copy() {
        return new DriverBatch(code, title, retries, unit, fxRate, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
