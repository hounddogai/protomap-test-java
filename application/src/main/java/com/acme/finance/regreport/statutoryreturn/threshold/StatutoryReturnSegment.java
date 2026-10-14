package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.text.Text;

/** A statutory return segment. Its code is unique within a tenant. */
public final class StatutoryReturnSegment {
    private final String code;
    private final String title;
    private int updatedAt;
    private final String summary;
    private int version;
    private StatutoryReturnSegmentStatus status;

    public StatutoryReturnSegment(
            String code,
            String title,
            int updatedAt,
            String summary,
            int version,
            StatutoryReturnSegmentStatus status) {
        this.code = code;
        this.title = title;
        this.updatedAt = updatedAt;
        this.summary = summary;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getSummary() {
        return summary;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public StatutoryReturnSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnSegmentStatus status) {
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

    public boolean canMoveTo(StatutoryReturnSegmentStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == StatutoryReturnSegmentStatus.REVOKED;
            }
            case GRANTED -> {
                return next == StatutoryReturnSegmentStatus.REVOKED || next == StatutoryReturnSegmentStatus.EXPIRED;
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

    public void moveTo(StatutoryReturnSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedValue() {
        return Math.round((double) version * (double) updatedAt * 100.0) / 100.0;
    }

    public StatutoryReturnSegment copy() {
        return new StatutoryReturnSegment(code, title, updatedAt, summary, version, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
