package com.acme.finance.leasing.remeasurement.allocation;

import com.acme.finance.kit.text.Text;

/** The record of a remeasurement claim and its current status. */
public final class RemeasurementClaim {
    private final String code;
    private final String title;
    private final String category;
    private final int limit;
    private final String description;
    private int createdAt;
    private final double approvalLimit;
    private final String channel;
    private final String locale;
    private final int endsAt;
    private final double budget;
    private RemeasurementClaimStatus status;

    public RemeasurementClaim(
            String code,
            String title,
            String category,
            int limit,
            String description,
            int createdAt,
            double approvalLimit,
            String channel,
            String locale,
            int endsAt,
            double budget,
            RemeasurementClaimStatus status) {
        this.code = code;
        this.title = title;
        this.category = category;
        this.limit = limit;
        this.description = description;
        this.createdAt = createdAt;
        this.approvalLimit = approvalLimit;
        this.channel = channel;
        this.locale = locale;
        this.endsAt = endsAt;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public int getLimit() {
        return limit;
    }

    public String getDescription() {
        return description;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getChannel() {
        return channel;
    }

    public String getLocale() {
        return locale;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public double getBudget() {
        return budget;
    }

    public RemeasurementClaimStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementClaimStatus status) {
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

    public boolean canMoveTo(RemeasurementClaimStatus next) {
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
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(RemeasurementClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "remeasurement claim", code);
    }

    public double weightedValue() {
        return Math.round(approvalLimit * (double) endsAt * 100.0) / 100.0;
    }

    public RemeasurementClaim copy() {
        return new RemeasurementClaim(
                code,
                title,
                category,
                limit,
                description,
                createdAt,
                approvalLimit,
                channel,
                locale,
                endsAt,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
