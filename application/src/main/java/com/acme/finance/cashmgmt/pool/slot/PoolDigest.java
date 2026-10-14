package com.acme.finance.cashmgmt.pool.slot;

import com.acme.finance.kit.text.Text;

/** The record of a pool digest and its current status. */
public final class PoolDigest {
    private final String code;
    private String name;
    private final double ceiling;
    private String notes;
    private final double budget;
    private int quantity;
    private String reviewer;
    private PoolDigestStatus status;

    public PoolDigest(
            String code,
            String name,
            double ceiling,
            String notes,
            double budget,
            int quantity,
            String reviewer,
            PoolDigestStatus status) {
        this.code = code;
        this.name = name;
        this.ceiling = ceiling;
        this.notes = notes;
        this.budget = budget;
        this.quantity = quantity;
        this.reviewer = reviewer;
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

    public double getCeiling() {
        return ceiling;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public double getBudget() {
        return budget;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public PoolDigestStatus getStatus() {
        return status;
    }

    public void setStatus(PoolDigestStatus status) {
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

    public boolean canMoveTo(PoolDigestStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == PoolDigestStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(PoolDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double netExposure() {
        return Math.round(ceiling * budget * 100.0) / 100.0;
    }

    public PoolDigest copy() {
        return new PoolDigest(code, name, ceiling, notes, budget, quantity, reviewer, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
