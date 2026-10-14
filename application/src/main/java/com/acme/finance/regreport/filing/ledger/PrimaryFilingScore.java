package com.acme.finance.regreport.filing.ledger;

import com.acme.finance.kit.text.Text;

/** One primary filing score, with what the planners need to act on it. */
public final class PrimaryFilingScore {
    private final String code;
    private final String name;
    private final boolean active;
    private final int capacity;
    private final String reviewer;
    private PrimaryFilingScoreStatus status;

    public PrimaryFilingScore(
            String code,
            String name,
            boolean active,
            int capacity,
            String reviewer,
            PrimaryFilingScoreStatus status) {
        this.code = code;
        this.name = name;
        this.active = active;
        this.capacity = capacity;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isActive() {
        return active;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getReviewer() {
        return reviewer;
    }

    public PrimaryFilingScoreStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryFilingScoreStatus status) {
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

    public boolean canMoveTo(PrimaryFilingScoreStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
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

    public void moveTo(PrimaryFilingScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary filing score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double measuredValue() {
        return (double) capacity;
    }

    public PrimaryFilingScore copy() {
        return new PrimaryFilingScore(code, name, active, capacity, reviewer, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
