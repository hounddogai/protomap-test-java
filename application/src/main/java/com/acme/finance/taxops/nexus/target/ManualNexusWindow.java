package com.acme.finance.taxops.nexus.target;

import com.acme.finance.kit.text.Text;

/** One manual nexus window, with what the planners need to act on it. */
public final class ManualNexusWindow {
    private final String code;
    private final String title;
    private final int graceDays;
    private final int batchSize;
    private final boolean archived;
    private final String entityCode;
    private final String timezone;
    private ManualNexusWindowStatus status;

    public ManualNexusWindow(
            String code,
            String title,
            int graceDays,
            int batchSize,
            boolean archived,
            String entityCode,
            String timezone,
            ManualNexusWindowStatus status) {
        this.code = code;
        this.title = title;
        this.graceDays = graceDays;
        this.batchSize = batchSize;
        this.archived = archived;
        this.entityCode = entityCode;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getTimezone() {
        return timezone;
    }

    public ManualNexusWindowStatus getStatus() {
        return status;
    }

    public void setStatus(ManualNexusWindowStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ManualNexusWindowStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == ManualNexusWindowStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ManualNexusWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual nexus window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double effectiveLoad() {
        return Math.round(((double) graceDays + (double) batchSize) * 100.0) / 100.0;
    }

    public ManualNexusWindow copy() {
        return new ManualNexusWindow(code, title, graceDays, batchSize, archived, entityCode, timezone, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
