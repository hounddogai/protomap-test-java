package com.acme.finance.investor.nav.draft;

import com.acme.finance.kit.text.Text;

/** One global nav threshold, with what the planners need to act on it. */
public final class GlobalNavThreshold {
    private String code;
    private final String title;
    private final boolean archived;
    private String externalRef;
    private final int limit;
    private final boolean pinned;
    private GlobalNavThresholdStatus status;

    public GlobalNavThreshold(
            String code,
            String title,
            boolean archived,
            String externalRef,
            int limit,
            boolean pinned,
            GlobalNavThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.archived = archived;
        this.externalRef = externalRef;
        this.limit = limit;
        this.pinned = pinned;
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

    public boolean isArchived() {
        return archived;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public int getLimit() {
        return limit;
    }

    public boolean isPinned() {
        return pinned;
    }

    public GlobalNavThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalNavThresholdStatus status) {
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

    public boolean canMoveTo(GlobalNavThresholdStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == GlobalNavThresholdStatus.REVOKED || next == GlobalNavThresholdStatus.EXPIRED;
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

    public void moveTo(GlobalNavThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global nav threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return (double) limit;
    }

    public GlobalNavThreshold copy() {
        return new GlobalNavThreshold(code, title, archived, externalRef, limit, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
