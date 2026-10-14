package com.acme.finance.regreport.filing.tier;

import com.acme.finance.kit.text.Text;

/** One strict filing request, with what the planners need to act on it. */
public final class StrictFilingRequest {
    private String code;
    private String title;
    private final boolean pinned;
    private final String currency;
    private final boolean archived;
    private int createdAt;
    private final int startsAt;
    private int updatedAt;
    private StrictFilingRequestStatus status;

    public StrictFilingRequest(
            String code,
            String title,
            boolean pinned,
            String currency,
            boolean archived,
            int createdAt,
            int startsAt,
            int updatedAt,
            StrictFilingRequestStatus status) {
        this.code = code;
        this.title = title;
        this.pinned = pinned;
        this.currency = currency;
        this.archived = archived;
        this.createdAt = createdAt;
        this.startsAt = startsAt;
        this.updatedAt = updatedAt;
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

    public boolean isPinned() {
        return pinned;
    }

    public String getCurrency() {
        return currency;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public StrictFilingRequestStatus getStatus() {
        return status;
    }

    public void setStatus(StrictFilingRequestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictFilingRequestStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == StrictFilingRequestStatus.FAILED;
            }
            case RUNNING -> {
                return next == StrictFilingRequestStatus.DONE;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StrictFilingRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict filing request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "strict filing request", code);
    }

    public double effectiveLoad() {
        return Math.round(((double) startsAt - (double) updatedAt) * 100.0) / 100.0;
    }

    public StrictFilingRequest copy() {
        return new StrictFilingRequest(code, title, pinned, currency, archived, createdAt, startsAt, updatedAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
