package com.acme.finance.taxops.nexus.checkpoint;

import com.acme.finance.kit.text.Text;

/** A tiered nexus estimate as the nexus team keeps it. */
public final class TieredNexusEstimate {
    private final String code;
    private final String name;
    private final boolean approved;
    private final String entityCode;
    private final double approvalLimit;
    private final int attempts;
    private final int windowDays;
    private final String segment;
    private final String ownerId;
    private final double cost;
    private final double interestRate;
    private TieredNexusEstimateStatus status;

    public TieredNexusEstimate(
            String code,
            String name,
            boolean approved,
            String entityCode,
            double approvalLimit,
            int attempts,
            int windowDays,
            String segment,
            String ownerId,
            double cost,
            double interestRate,
            TieredNexusEstimateStatus status) {
        this.code = code;
        this.name = name;
        this.approved = approved;
        this.entityCode = entityCode;
        this.approvalLimit = approvalLimit;
        this.attempts = attempts;
        this.windowDays = windowDays;
        this.segment = segment;
        this.ownerId = ownerId;
        this.cost = cost;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getSegment() {
        return segment;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getCost() {
        return cost;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public TieredNexusEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(TieredNexusEstimateStatus status) {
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

    public boolean canMoveTo(TieredNexusEstimateStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredNexusEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered nexus estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedExposure() {
        return Math.round(((double) windowDays + cost) * 100.0) / 100.0;
    }

    public TieredNexusEstimate copy() {
        return new TieredNexusEstimate(
                code,
                name,
                approved,
                entityCode,
                approvalLimit,
                attempts,
                windowDays,
                segment,
                ownerId,
                cost,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
