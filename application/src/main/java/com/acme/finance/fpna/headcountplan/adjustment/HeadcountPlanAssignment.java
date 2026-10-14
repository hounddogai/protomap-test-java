package com.acme.finance.fpna.headcountplan.adjustment;

import com.acme.finance.kit.text.Text;

/** A headcount plan assignment. Its code is unique within a tenant. */
public final class HeadcountPlanAssignment {
    private final String code;
    private String name;
    private String counterparty;
    private int createdAt;
    private final double cost;
    private int version;
    private double ratio;
    private final int bookingDate;
    private final int attempts;
    private final int capacity;
    private HeadcountPlanAssignmentStatus status;

    public HeadcountPlanAssignment(
            String code,
            String name,
            String counterparty,
            int createdAt,
            double cost,
            int version,
            double ratio,
            int bookingDate,
            int attempts,
            int capacity,
            HeadcountPlanAssignmentStatus status) {
        this.code = code;
        this.name = name;
        this.counterparty = counterparty;
        this.createdAt = createdAt;
        this.cost = cost;
        this.version = version;
        this.ratio = ratio;
        this.bookingDate = bookingDate;
        this.attempts = attempts;
        this.capacity = capacity;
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

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getCost() {
        return cost;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getCapacity() {
        return capacity;
    }

    public HeadcountPlanAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanAssignmentStatus status) {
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

    public boolean canMoveTo(HeadcountPlanAssignmentStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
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

    public void moveTo(HeadcountPlanAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double weightedVolume() {
        return Math.round(cost * (double) createdAt * 100.0) / 100.0;
    }

    public HeadcountPlanAssignment copy() {
        return new HeadcountPlanAssignment(
                code,
                name,
                counterparty,
                createdAt,
                cost,
                version,
                ratio,
                bookingDate,
                attempts,
                capacity,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
