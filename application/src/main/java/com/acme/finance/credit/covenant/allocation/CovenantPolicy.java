package com.acme.finance.credit.covenant.allocation;

import com.acme.finance.kit.text.Text;

/** A covenant policy. Its code is unique within a tenant. */
public final class CovenantPolicy {
    private final String code;
    private final String name;
    private final double exposure;
    private final String description;
    private final int graceDays;
    private final boolean visible;
    private final double maximum;
    private final double threshold;
    private final double interestRate;
    private CovenantPolicyStatus status;

    public CovenantPolicy(
            String code,
            String name,
            double exposure,
            String description,
            int graceDays,
            boolean visible,
            double maximum,
            double threshold,
            double interestRate,
            CovenantPolicyStatus status) {
        this.code = code;
        this.name = name;
        this.exposure = exposure;
        this.description = description;
        this.graceDays = graceDays;
        this.visible = visible;
        this.maximum = maximum;
        this.threshold = threshold;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getExposure() {
        return exposure;
    }

    public String getDescription() {
        return description;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public CovenantPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantPolicyStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CovenantPolicyStatus next) {
        switch (status) {
            case IDLE -> {
                return next == CovenantPolicyStatus.WARMING || next == CovenantPolicyStatus.DRAINING;
            }
            case WARMING -> {
                return next == CovenantPolicyStatus.DRAINING || next == CovenantPolicyStatus.STOPPED;
            }
            case READY -> {
                return next == CovenantPolicyStatus.DRAINING || next == CovenantPolicyStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CovenantPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedTotal() {
        return Math.round(interestRate * exposure * 100.0) / 100.0;
    }

    public CovenantPolicy copy() {
        return new CovenantPolicy(
                code,
                name,
                exposure,
                description,
                graceDays,
                visible,
                maximum,
                threshold,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
