package com.acme.finance.taxops.nexus.overrideitem;

import com.acme.finance.kit.text.Text;

/** A batched nexus profile. Its code is unique within a tenant. */
public final class BatchedNexusProfile {
    private final String code;
    private final String title;
    private final double minimum;
    private final int windowDays;
    private final double interestRate;
    private int version;
    private final String ownerId;
    private final boolean archived;
    private final double floorValue;
    private BatchedNexusProfileStatus status;

    public BatchedNexusProfile(
            String code,
            String title,
            double minimum,
            int windowDays,
            double interestRate,
            int version,
            String ownerId,
            boolean archived,
            double floorValue,
            BatchedNexusProfileStatus status) {
        this.code = code;
        this.title = title;
        this.minimum = minimum;
        this.windowDays = windowDays;
        this.interestRate = interestRate;
        this.version = version;
        this.ownerId = ownerId;
        this.archived = archived;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public BatchedNexusProfileStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedNexusProfileStatus status) {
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

    public boolean canMoveTo(BatchedNexusProfileStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == BatchedNexusProfileStatus.CLOSED;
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

    public void moveTo(BatchedNexusProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched nexus profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double adjustedValue() {
        return Math.round(interestRate * floorValue * 100.0) / 100.0;
    }

    public BatchedNexusProfile copy() {
        return new BatchedNexusProfile(
                code,
                title,
                minimum,
                windowDays,
                interestRate,
                version,
                ownerId,
                archived,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
