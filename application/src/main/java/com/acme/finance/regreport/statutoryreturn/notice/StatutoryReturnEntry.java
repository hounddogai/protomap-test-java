package com.acme.finance.regreport.statutoryreturn.notice;

import com.acme.finance.kit.text.Text;

/** One statutory return entry, with what the planners need to act on it. */
public final class StatutoryReturnEntry {
    private final String code;
    private final String name;
    private final String category;
    private final int priority;
    private int expiresAt;
    private StatutoryReturnEntryStatus status;

    public StatutoryReturnEntry(
            String code,
            String name,
            String category,
            int priority,
            int expiresAt,
            StatutoryReturnEntryStatus status) {
        this.code = code;
        this.name = name;
        this.category = category;
        this.priority = priority;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public int getPriority() {
        return priority;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public StatutoryReturnEntryStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnEntryStatus status) {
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

    public boolean canMoveTo(StatutoryReturnEntryStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == StatutoryReturnEntryStatus.ACTIVE || next == StatutoryReturnEntryStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == StatutoryReturnEntryStatus.SUSPENDED || next == StatutoryReturnEntryStatus.CLOSED;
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

    public void moveTo(StatutoryReturnEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveExposure() {
        return Math.round(((double) priority + (double) expiresAt) * 100.0) / 100.0;
    }

    public StatutoryReturnEntry copy() {
        return new StatutoryReturnEntry(code, name, category, priority, expiresAt, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
