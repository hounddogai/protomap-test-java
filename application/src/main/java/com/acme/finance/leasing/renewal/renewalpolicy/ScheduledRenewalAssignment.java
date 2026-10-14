package com.acme.finance.leasing.renewal.renewalpolicy;

import com.acme.finance.kit.text.Text;

/** One scheduled renewal assignment, with what the planners need to act on it. */
public final class ScheduledRenewalAssignment {
    private final String code;
    private final String name;
    private final boolean archived;
    private String counterparty;
    private final double score;
    private double floorValue;
    private final boolean pinned;
    private int endsAt;
    private final int updatedAt;
    private final double maximum;
    private final int startsAt;
    private ScheduledRenewalAssignmentStatus status;

    public ScheduledRenewalAssignment(
            String code,
            String name,
            boolean archived,
            String counterparty,
            double score,
            double floorValue,
            boolean pinned,
            int endsAt,
            int updatedAt,
            double maximum,
            int startsAt,
            ScheduledRenewalAssignmentStatus status) {
        this.code = code;
        this.name = name;
        this.archived = archived;
        this.counterparty = counterparty;
        this.score = score;
        this.floorValue = floorValue;
        this.pinned = pinned;
        this.endsAt = endsAt;
        this.updatedAt = updatedAt;
        this.maximum = maximum;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public double getScore() {
        return score;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public ScheduledRenewalAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledRenewalAssignmentStatus status) {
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

    public boolean canMoveTo(ScheduledRenewalAssignmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ScheduledRenewalAssignmentStatus.REJECTED || next == ScheduledRenewalAssignmentStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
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

    public void moveTo(ScheduledRenewalAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled renewal assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedVolume() {
        return Math.round(score * (double) updatedAt * 100.0) / 100.0;
    }

    public ScheduledRenewalAssignment copy() {
        return new ScheduledRenewalAssignment(
                code,
                name,
                archived,
                counterparty,
                score,
                floorValue,
                pinned,
                endsAt,
                updatedAt,
                maximum,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
