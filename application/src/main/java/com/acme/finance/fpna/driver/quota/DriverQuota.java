package com.acme.finance.fpna.driver.quota;

import com.acme.finance.kit.text.Text;

/** One driver quota, with what the planners need to act on it. */
public final class DriverQuota {
    private final String code;
    private String title;
    private int capacity;
    private final String summary;
    private final boolean pinned;
    private int updatedAt;
    private String segment;
    private int startsAt;
    private int durationMinutes;
    private DriverQuotaStatus status;

    public DriverQuota(
            String code,
            String title,
            int capacity,
            String summary,
            boolean pinned,
            int updatedAt,
            String segment,
            int startsAt,
            int durationMinutes,
            DriverQuotaStatus status) {
        this.code = code;
        this.title = title;
        this.capacity = capacity;
        this.summary = summary;
        this.pinned = pinned;
        this.updatedAt = updatedAt;
        this.segment = segment;
        this.startsAt = startsAt;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getSummary() {
        return summary;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public DriverQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(DriverQuotaStatus status) {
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

    public boolean canMoveTo(DriverQuotaStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == DriverQuotaStatus.PENDING || next == DriverQuotaStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == DriverQuotaStatus.SUSPENDED;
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

    public void moveTo(DriverQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double effectiveTotal() {
        return Math.round(((double) startsAt - (double) updatedAt) * 100.0) / 100.0;
    }

    public DriverQuota copy() {
        return new DriverQuota(
                code,
                title,
                capacity,
                summary,
                pinned,
                updatedAt,
                segment,
                startsAt,
                durationMinutes,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
