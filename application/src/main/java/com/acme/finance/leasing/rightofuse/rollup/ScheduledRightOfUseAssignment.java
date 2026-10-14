package com.acme.finance.leasing.rightofuse.rollup;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One scheduled right of use assignment, with what the planners need to act on it. */
public final class ScheduledRightOfUseAssignment {
    private final String code;
    private final String title;
    private final String description;
    private final Map<String, String> attributes;
    private final boolean pinned;
    private final double exposure;
    private ScheduledRightOfUseAssignmentStatus status;

    public ScheduledRightOfUseAssignment(
            String code,
            String title,
            String description,
            Map<String, String> attributes,
            boolean pinned,
            double exposure,
            ScheduledRightOfUseAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.attributes = attributes;
        this.pinned = pinned;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getExposure() {
        return exposure;
    }

    public ScheduledRightOfUseAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledRightOfUseAssignmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduledRightOfUseAssignmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ScheduledRightOfUseAssignmentStatus.APPROVED || next == ScheduledRightOfUseAssignmentStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScheduledRightOfUseAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled right of use assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "scheduled right of use assignment", code);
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

    public double measuredValue() {
        return exposure;
    }

    public ScheduledRightOfUseAssignment copy() {
        return new ScheduledRightOfUseAssignment(code, title, description, attributes, pinned, exposure, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
