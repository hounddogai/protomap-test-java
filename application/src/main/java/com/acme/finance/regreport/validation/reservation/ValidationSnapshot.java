package com.acme.finance.regreport.validation.reservation;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a validation snapshot and its current status. */
public final class ValidationSnapshot {
    private final String code;
    private String title;
    private final int priority;
    private String notes;
    private final List<String> tags;
    private ValidationSnapshotStatus status;

    public ValidationSnapshot(
            String code,
            String title,
            int priority,
            String notes,
            List<String> tags,
            ValidationSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.priority = priority;
        this.notes = notes;
        this.tags = tags;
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

    public int getPriority() {
        return priority;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public List<String> getTags() {
        return tags;
    }

    public ValidationSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationSnapshotStatus status) {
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

    public boolean canMoveTo(ValidationSnapshotStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == ValidationSnapshotStatus.COMPLETED || next == ValidationSnapshotStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == ValidationSnapshotStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ValidationSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double measuredValue() {
        return (double) priority;
    }

    public ValidationSnapshot copy() {
        return new ValidationSnapshot(code, title, priority, notes, tags, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
