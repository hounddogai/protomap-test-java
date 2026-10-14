package com.acme.finance.regreport.statutoryreturn.template;

import com.acme.finance.kit.text.Text;

/** One statutory return allocation, with what the planners need to act on it. */
public final class StatutoryReturnAllocation {
    private final String code;
    private final String label;
    private int version;
    private final String checksum;
    private int endsAt;
    private final String ownerId;
    private StatutoryReturnAllocationStatus status;

    public StatutoryReturnAllocation(
            String code,
            String label,
            int version,
            String checksum,
            int endsAt,
            String ownerId,
            StatutoryReturnAllocationStatus status) {
        this.code = code;
        this.label = label;
        this.version = version;
        this.checksum = checksum;
        this.endsAt = endsAt;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getChecksum() {
        return checksum;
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

    public StatutoryReturnAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnAllocationStatus status) {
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

    public boolean canMoveTo(StatutoryReturnAllocationStatus next) {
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
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == StatutoryReturnAllocationStatus.SUSPENDED || next == StatutoryReturnAllocationStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == StatutoryReturnAllocationStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(StatutoryReturnAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "statutory return allocation", code);
    }

    public double netVolume() {
        return Math.round(((double) endsAt + (double) version) * 100.0) / 100.0;
    }

    public StatutoryReturnAllocation copy() {
        return new StatutoryReturnAllocation(code, label, version, checksum, endsAt, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
