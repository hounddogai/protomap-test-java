package com.acme.finance.leasing.remeasurement.proposal;

import com.acme.finance.kit.text.Text;

/** A remeasurement proposal as the remeasurement team keeps it. */
public final class RemeasurementProposal {
    private final String code;
    private final String name;
    private final String segment;
    private final String country;
    private final int durationMinutes;
    private final int capacity;
    private int updatedAt;
    private final String description;
    private RemeasurementProposalStatus status;

    public RemeasurementProposal(
            String code,
            String name,
            String segment,
            String country,
            int durationMinutes,
            int capacity,
            int updatedAt,
            String description,
            RemeasurementProposalStatus status) {
        this.code = code;
        this.name = name;
        this.segment = segment;
        this.country = country;
        this.durationMinutes = durationMinutes;
        this.capacity = capacity;
        this.updatedAt = updatedAt;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getSegment() {
        return segment;
    }

    public String getCountry() {
        return country;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getDescription() {
        return description;
    }

    public RemeasurementProposalStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementProposalStatus status) {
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

    public boolean canMoveTo(RemeasurementProposalStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == RemeasurementProposalStatus.GRANTED || next == RemeasurementProposalStatus.EXPIRED;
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
                return next == RemeasurementProposalStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(RemeasurementProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double netValue() {
        return Math.round((double) capacity * (double) updatedAt * 100.0) / 100.0;
    }

    public RemeasurementProposal copy() {
        return new RemeasurementProposal(
                code,
                name,
                segment,
                country,
                durationMinutes,
                capacity,
                updatedAt,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
