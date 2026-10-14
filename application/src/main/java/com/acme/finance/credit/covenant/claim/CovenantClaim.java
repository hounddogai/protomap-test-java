package com.acme.finance.credit.covenant.claim;

import com.acme.finance.kit.text.Text;

/** One covenant claim, with what the planners need to act on it. */
public final class CovenantClaim {
    private final String code;
    private String label;
    private final double floorValue;
    private double ceiling;
    private int priority;
    private String country;
    private double maximum;
    private int expiresAt;
    private final int retries;
    private CovenantClaimStatus status;

    public CovenantClaim(
            String code,
            String label,
            double floorValue,
            double ceiling,
            int priority,
            String country,
            double maximum,
            int expiresAt,
            int retries,
            CovenantClaimStatus status) {
        this.code = code;
        this.label = label;
        this.floorValue = floorValue;
        this.ceiling = ceiling;
        this.priority = priority;
        this.country = country;
        this.maximum = maximum;
        this.expiresAt = expiresAt;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getRetries() {
        return retries;
    }

    public CovenantClaimStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantClaimStatus status) {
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

    public boolean canMoveTo(CovenantClaimStatus next) {
        switch (status) {
            case NEW -> {
                return next == CovenantClaimStatus.DONE || next == CovenantClaimStatus.FAILED;
            }
            case QUEUED -> {
                return next == CovenantClaimStatus.RUNNING;
            }
            case RUNNING -> {
                return next == CovenantClaimStatus.DONE || next == CovenantClaimStatus.FAILED;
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

    public void moveTo(CovenantClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedLoad() {
        return Math.round(((double) retries - floorValue) * 100.0) / 100.0;
    }

    public CovenantClaim copy() {
        return new CovenantClaim(
                code,
                label,
                floorValue,
                ceiling,
                priority,
                country,
                maximum,
                expiresAt,
                retries,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
