package com.acme.finance.investor.capitalcall.milestone;

import com.acme.finance.kit.text.Text;

/** The record of a capital call milestone and its current status. */
public final class CapitalCallMilestone {
    private String code;
    private String label;
    private final String ownerId;
    private final String description;
    private final int capacity;
    private final String currency;
    private int revision;
    private final String name;
    private int createdAt;
    private final int startsAt;
    private CapitalCallMilestoneStatus status;

    public CapitalCallMilestone(
            String code,
            String label,
            String ownerId,
            String description,
            int capacity,
            String currency,
            int revision,
            String name,
            int createdAt,
            int startsAt,
            CapitalCallMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.ownerId = ownerId;
        this.description = description;
        this.capacity = capacity;
        this.currency = currency;
        this.revision = revision;
        this.name = name;
        this.createdAt = createdAt;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getDescription() {
        return description;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getCurrency() {
        return currency;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getName() {
        return name;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public CapitalCallMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallMilestoneStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CapitalCallMilestoneStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CapitalCallMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedValue() {
        return Math.round(((double) capacity + (double) revision) * 100.0) / 100.0;
    }

    public CapitalCallMilestone copy() {
        return new CapitalCallMilestone(
                code,
                label,
                ownerId,
                description,
                capacity,
                currency,
                revision,
                name,
                createdAt,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
