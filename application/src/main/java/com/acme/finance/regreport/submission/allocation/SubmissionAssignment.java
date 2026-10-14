package com.acme.finance.regreport.submission.allocation;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a submission assignment and its current status. */
public final class SubmissionAssignment {
    private String code;
    private String name;
    private final boolean archived;
    private final int durationMinutes;
    private final boolean visible;
    private double maximum;
    private final Map<String, String> attributes;
    private SubmissionAssignmentStatus status;

    public SubmissionAssignment(
            String code,
            String name,
            boolean archived,
            int durationMinutes,
            boolean visible,
            double maximum,
            Map<String, String> attributes,
            SubmissionAssignmentStatus status) {
        this.code = code;
        this.name = name;
        this.archived = archived;
        this.durationMinutes = durationMinutes;
        this.visible = visible;
        this.maximum = maximum;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public SubmissionAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionAssignmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SubmissionAssignmentStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == SubmissionAssignmentStatus.DRAINING;
            }
            case DRAINING -> {
                return next == SubmissionAssignmentStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(SubmissionAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "submission assignment", code);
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

    public double projectedTotal() {
        return Math.round((maximum - (double) durationMinutes) * 100.0) / 100.0;
    }

    public SubmissionAssignment copy() {
        return new SubmissionAssignment(code, name, archived, durationMinutes, visible, maximum, attributes, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
