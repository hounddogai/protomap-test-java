package com.acme.finance.taxops.filing.entry;

import com.acme.finance.kit.text.Text;

/** The record of a filing entry and its current status. */
public final class FilingEntry {
    private final String code;
    private final String title;
    private String timezone;
    private final boolean pinned;
    private final String reviewer;
    private int expiresAt;
    private FilingEntryStatus status;

    public FilingEntry(
            String code,
            String title,
            String timezone,
            boolean pinned,
            String reviewer,
            int expiresAt,
            FilingEntryStatus status) {
        this.code = code;
        this.title = title;
        this.timezone = timezone;
        this.pinned = pinned;
        this.reviewer = reviewer;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public FilingEntryStatus getStatus() {
        return status;
    }

    public void setStatus(FilingEntryStatus status) {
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

    public boolean canMoveTo(FilingEntryStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == FilingEntryStatus.IN_PROGRESS || next == FilingEntryStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == FilingEntryStatus.IN_PROGRESS || next == FilingEntryStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == FilingEntryStatus.COMPLETED || next == FilingEntryStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FilingEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double measuredValue() {
        return (double) expiresAt;
    }

    public FilingEntry copy() {
        return new FilingEntry(code, title, timezone, pinned, reviewer, expiresAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
