package com.acme.finance.regreport.attestation.tier;

import com.acme.finance.kit.text.Text;

/** One pending attestation milestone, with what the planners need to act on it. */
public final class PendingAttestationMilestone {
    private final String code;
    private String name;
    private final int valueDate;
    private final boolean pinned;
    private double ratio;
    private int expiresAt;
    private final double threshold;
    private final double taxRate;
    private final String externalRef;
    private PendingAttestationMilestoneStatus status;

    public PendingAttestationMilestone(
            String code,
            String name,
            int valueDate,
            boolean pinned,
            double ratio,
            int expiresAt,
            double threshold,
            double taxRate,
            String externalRef,
            PendingAttestationMilestoneStatus status) {
        this.code = code;
        this.name = name;
        this.valueDate = valueDate;
        this.pinned = pinned;
        this.ratio = ratio;
        this.expiresAt = expiresAt;
        this.threshold = threshold;
        this.taxRate = taxRate;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getValueDate() {
        return valueDate;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public PendingAttestationMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(PendingAttestationMilestoneStatus status) {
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

    public boolean canMoveTo(PendingAttestationMilestoneStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == PendingAttestationMilestoneStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PendingAttestationMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending attestation milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "pending attestation milestone", code);
    }

    public double projectedExposure() {
        return Math.round((taxRate - threshold) * 100.0) / 100.0;
    }

    public PendingAttestationMilestone copy() {
        return new PendingAttestationMilestone(
                code,
                name,
                valueDate,
                pinned,
                ratio,
                expiresAt,
                threshold,
                taxRate,
                externalRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
