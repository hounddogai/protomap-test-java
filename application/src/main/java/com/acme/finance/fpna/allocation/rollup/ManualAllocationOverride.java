package com.acme.finance.fpna.allocation.rollup;

import com.acme.finance.kit.text.Text;

/** A manual allocation override. Its code is unique within a tenant. */
public final class ManualAllocationOverride {
    private final String code;
    private final String name;
    private final double exposure;
    private final double score;
    private final double interestRate;
    private final double ratio;
    private final double approvalLimit;
    private final String timezone;
    private final boolean active;
    private final boolean archived;
    private final double cost;
    private ManualAllocationOverrideStatus status;

    public ManualAllocationOverride(
            String code,
            String name,
            double exposure,
            double score,
            double interestRate,
            double ratio,
            double approvalLimit,
            String timezone,
            boolean active,
            boolean archived,
            double cost,
            ManualAllocationOverrideStatus status) {
        this.code = code;
        this.name = name;
        this.exposure = exposure;
        this.score = score;
        this.interestRate = interestRate;
        this.ratio = ratio;
        this.approvalLimit = approvalLimit;
        this.timezone = timezone;
        this.active = active;
        this.archived = archived;
        this.cost = cost;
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

    public double getScore() {
        return score;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getRatio() {
        return ratio;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getTimezone() {
        return timezone;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getCost() {
        return cost;
    }

    public ManualAllocationOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(ManualAllocationOverrideStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ManualAllocationOverrideStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == ManualAllocationOverrideStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ManualAllocationOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual allocation override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedValue() {
        return Math.round((cost - score) * 100.0) / 100.0;
    }

    public ManualAllocationOverride copy() {
        return new ManualAllocationOverride(
                code,
                name,
                exposure,
                score,
                interestRate,
                ratio,
                approvalLimit,
                timezone,
                active,
                archived,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
