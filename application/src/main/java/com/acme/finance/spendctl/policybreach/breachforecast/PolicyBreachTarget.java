package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.text.Text;

/** One policy breach target, with what the planners need to act on it. */
public final class PolicyBreachTarget {
    private final String code;
    private final String name;
    private final String description;
    private final boolean approved;
    private final String entityCode;
    private final String timezone;
    private int createdAt;
    private final String checksum;
    private final double threshold;
    private PolicyBreachTargetStatus status;

    public PolicyBreachTarget(
            String code,
            String name,
            String description,
            boolean approved,
            String entityCode,
            String timezone,
            int createdAt,
            String checksum,
            double threshold,
            PolicyBreachTargetStatus status) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.approved = approved;
        this.entityCode = entityCode;
        this.timezone = timezone;
        this.createdAt = createdAt;
        this.checksum = checksum;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getThreshold() {
        return threshold;
    }

    public PolicyBreachTargetStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachTargetStatus status) {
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

    public boolean canMoveTo(PolicyBreachTargetStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == PolicyBreachTargetStatus.APPROVED || next == PolicyBreachTargetStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PolicyBreachTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double weightedTotal() {
        return Math.round((threshold - (double) createdAt) * 100.0) / 100.0;
    }

    public PolicyBreachTarget copy() {
        return new PolicyBreachTarget(
                code,
                name,
                description,
                approved,
                entityCode,
                timezone,
                createdAt,
                checksum,
                threshold,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
