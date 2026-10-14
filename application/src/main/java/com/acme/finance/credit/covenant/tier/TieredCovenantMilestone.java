package com.acme.finance.credit.covenant.tier;

import com.acme.finance.kit.text.Text;

/** A tiered covenant milestone. Its code is unique within a tenant. */
public final class TieredCovenantMilestone {
    private String code;
    private String name;
    private final String externalRef;
    private int endsAt;
    private String ledgerCode;
    private final boolean pinned;
    private final boolean active;
    private TieredCovenantMilestoneStatus status;

    public TieredCovenantMilestone(
            String code,
            String name,
            String externalRef,
            int endsAt,
            String ledgerCode,
            boolean pinned,
            boolean active,
            TieredCovenantMilestoneStatus status) {
        this.code = code;
        this.name = name;
        this.externalRef = externalRef;
        this.endsAt = endsAt;
        this.ledgerCode = ledgerCode;
        this.pinned = pinned;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public boolean isPinned() {
        return pinned;
    }

    public boolean isActive() {
        return active;
    }

    public TieredCovenantMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(TieredCovenantMilestoneStatus status) {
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

    public boolean canMoveTo(TieredCovenantMilestoneStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == TieredCovenantMilestoneStatus.SUSPENDED;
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

    public void moveTo(TieredCovenantMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered covenant milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double measuredValue() {
        return (double) endsAt;
    }

    public TieredCovenantMilestone copy() {
        return new TieredCovenantMilestone(code, name, externalRef, endsAt, ledgerCode, pinned, active, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
