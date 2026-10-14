package com.acme.finance.investor.allocation.cycle;

import com.acme.finance.kit.text.Text;

/** A scheduled allocation cycle. Its code is unique within a tenant. */
public final class ScheduledAllocationCycle {
    private String code;
    private final String name;
    private int endsAt;
    private String ownerId;
    private final String checksum;
    private final String counterparty;
    private ScheduledAllocationCycleStatus status;

    public ScheduledAllocationCycle(
            String code,
            String name,
            int endsAt,
            String ownerId,
            String checksum,
            String counterparty,
            ScheduledAllocationCycleStatus status) {
        this.code = code;
        this.name = name;
        this.endsAt = endsAt;
        this.ownerId = ownerId;
        this.checksum = checksum;
        this.counterparty = counterparty;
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

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public ScheduledAllocationCycleStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledAllocationCycleStatus status) {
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

    public boolean canMoveTo(ScheduledAllocationCycleStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == ScheduledAllocationCycleStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                return next == ScheduledAllocationCycleStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledAllocationCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled allocation cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return (double) endsAt;
    }

    public ScheduledAllocationCycle copy() {
        return new ScheduledAllocationCycle(code, name, endsAt, ownerId, checksum, counterparty, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
