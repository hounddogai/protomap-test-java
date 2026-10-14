package com.acme.finance.leasing.renewal.assignment;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a renewal assignment and its current status. */
public final class RenewalAssignment {
    private final String code;
    private final String label;
    private final int durationMinutes;
    private final boolean active;
    private final int graceDays;
    private int endsAt;
    private int revision;
    private final boolean archived;
    private final String description;
    private final Map<String, String> attributes;
    private RenewalAssignmentStatus status;

    public RenewalAssignment(
            String code,
            String label,
            int durationMinutes,
            boolean active,
            int graceDays,
            int endsAt,
            int revision,
            boolean archived,
            String description,
            Map<String, String> attributes,
            RenewalAssignmentStatus status) {
        this.code = code;
        this.label = label;
        this.durationMinutes = durationMinutes;
        this.active = active;
        this.graceDays = graceDays;
        this.endsAt = endsAt;
        this.revision = revision;
        this.archived = archived;
        this.description = description;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public boolean isActive() {
        return active;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getDescription() {
        return description;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public RenewalAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalAssignmentStatus status) {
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

    public boolean canMoveTo(RenewalAssignmentStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(RenewalAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double projectedExposure() {
        return Math.round(((double) graceDays + (double) durationMinutes) * 100.0) / 100.0;
    }

    public RenewalAssignment copy() {
        return new RenewalAssignment(
                code,
                label,
                durationMinutes,
                active,
                graceDays,
                endsAt,
                revision,
                archived,
                description,
                attributes,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
