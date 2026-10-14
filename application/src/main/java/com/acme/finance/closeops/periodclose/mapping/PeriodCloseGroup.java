package com.acme.finance.closeops.periodclose.mapping;

import com.acme.finance.kit.text.Text;

/** One period close group, with what the planners need to act on it. */
public final class PeriodCloseGroup {
    private final String code;
    private final String name;
    private int createdAt;
    private final double cost;
    private final String ledgerCode;
    private final String description;
    private PeriodCloseGroupStatus status;

    public PeriodCloseGroup(
            String code,
            String name,
            int createdAt,
            double cost,
            String ledgerCode,
            String description,
            PeriodCloseGroupStatus status) {
        this.code = code;
        this.name = name;
        this.createdAt = createdAt;
        this.cost = cost;
        this.ledgerCode = ledgerCode;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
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

    public double getCost() {
        return cost;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getDescription() {
        return description;
    }

    public PeriodCloseGroupStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseGroupStatus status) {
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

    public boolean canMoveTo(PeriodCloseGroupStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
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

    public void moveTo(PeriodCloseGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveTotal() {
        return Math.round(((double) createdAt + cost) * 100.0) / 100.0;
    }

    public PeriodCloseGroup copy() {
        return new PeriodCloseGroup(code, name, createdAt, cost, ledgerCode, description, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
