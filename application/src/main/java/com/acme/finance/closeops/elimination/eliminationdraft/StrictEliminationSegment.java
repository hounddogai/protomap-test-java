package com.acme.finance.closeops.elimination.eliminationdraft;

import com.acme.finance.kit.text.Text;

/** A strict elimination segment. Its code is unique within a tenant. */
public final class StrictEliminationSegment {
    private String code;
    private String title;
    private final double rate;
    private final int capacity;
    private final String region;
    private final boolean active;
    private final double maximum;
    private int revision;
    private int expiresAt;
    private StrictEliminationSegmentStatus status;

    public StrictEliminationSegment(
            String code,
            String title,
            double rate,
            int capacity,
            String region,
            boolean active,
            double maximum,
            int revision,
            int expiresAt,
            StrictEliminationSegmentStatus status) {
        this.code = code;
        this.title = title;
        this.rate = rate;
        this.capacity = capacity;
        this.region = region;
        this.active = active;
        this.maximum = maximum;
        this.revision = revision;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getRate() {
        return rate;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getRegion() {
        return region;
    }

    public boolean isActive() {
        return active;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public StrictEliminationSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(StrictEliminationSegmentStatus status) {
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

    public boolean canMoveTo(StrictEliminationSegmentStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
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
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StrictEliminationSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict elimination segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "strict elimination segment", code);
    }

    public double netValue() {
        return Math.round((double) expiresAt * rate * 100.0) / 100.0;
    }

    public StrictEliminationSegment copy() {
        return new StrictEliminationSegment(
                code,
                title,
                rate,
                capacity,
                region,
                active,
                maximum,
                revision,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
