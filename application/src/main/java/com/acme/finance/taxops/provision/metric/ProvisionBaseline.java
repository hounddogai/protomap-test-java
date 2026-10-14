package com.acme.finance.taxops.provision.metric;

import com.acme.finance.kit.text.Text;

/** The record of a provision baseline and its current status. */
public final class ProvisionBaseline {
    private final String code;
    private final String name;
    private final boolean active;
    private final int retries;
    private final double fxRate;
    private final int attempts;
    private final double floorValue;
    private ProvisionBaselineStatus status;

    public ProvisionBaseline(
            String code,
            String name,
            boolean active,
            int retries,
            double fxRate,
            int attempts,
            double floorValue,
            ProvisionBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.active = active;
        this.retries = retries;
        this.fxRate = fxRate;
        this.attempts = attempts;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isActive() {
        return active;
    }

    public int getRetries() {
        return retries;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public ProvisionBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionBaselineStatus status) {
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

    public boolean canMoveTo(ProvisionBaselineStatus next) {
        switch (status) {
            case NEW -> {
                return next == ProvisionBaselineStatus.RUNNING || next == ProvisionBaselineStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == ProvisionBaselineStatus.DONE;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ProvisionBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedVolume() {
        return Math.round(((double) attempts - (double) retries) * 100.0) / 100.0;
    }

    public ProvisionBaseline copy() {
        return new ProvisionBaseline(code, name, active, retries, fxRate, attempts, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
