package com.acme.finance.fpna.allocation.checkpoint;

import com.acme.finance.kit.text.Text;

/** One legacy allocation record, with what the planners need to act on it. */
public final class LegacyAllocationRecord {
    private final String code;
    private final String label;
    private final String channel;
    private final boolean pinned;
    private int endsAt;
    private final int durationMinutes;
    private LegacyAllocationRecordStatus status;

    public LegacyAllocationRecord(
            String code,
            String label,
            String channel,
            boolean pinned,
            int endsAt,
            int durationMinutes,
            LegacyAllocationRecordStatus status) {
        this.code = code;
        this.label = label;
        this.channel = channel;
        this.pinned = pinned;
        this.endsAt = endsAt;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getChannel() {
        return channel;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public LegacyAllocationRecordStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyAllocationRecordStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyAllocationRecordStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == LegacyAllocationRecordStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == LegacyAllocationRecordStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == LegacyAllocationRecordStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(LegacyAllocationRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy allocation record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "legacy allocation record", code);
    }

    public double adjustedExposure() {
        return Math.round((double) durationMinutes * (double) endsAt * 100.0) / 100.0;
    }

    public LegacyAllocationRecord copy() {
        return new LegacyAllocationRecord(code, label, channel, pinned, endsAt, durationMinutes, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
