package com.acme.finance.fpna.driver.snapshot;

import com.acme.finance.kit.text.Text;

/** A global driver milestone as the driver team keeps it. */
public final class GlobalDriverMilestone {
    private final String code;
    private String label;
    private int updatedAt;
    private final String title;
    private final int attempts;
    private final int expiresAt;
    private final int priority;
    private String notes;
    private final String contactEmail;
    private final int valueDate;
    private GlobalDriverMilestoneStatus status;

    public GlobalDriverMilestone(
            String code,
            String label,
            int updatedAt,
            String title,
            int attempts,
            int expiresAt,
            int priority,
            String notes,
            String contactEmail,
            int valueDate,
            GlobalDriverMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.updatedAt = updatedAt;
        this.title = title;
        this.attempts = attempts;
        this.expiresAt = expiresAt;
        this.priority = priority;
        this.notes = notes;
        this.contactEmail = contactEmail;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getTitle() {
        return title;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getExpiresAt() {
        return expiresAt;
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

    public String getContactEmail() {
        return contactEmail;
    }

    public int getValueDate() {
        return valueDate;
    }

    public GlobalDriverMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalDriverMilestoneStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalDriverMilestoneStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == GlobalDriverMilestoneStatus.REOPENED || next == GlobalDriverMilestoneStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalDriverMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global driver milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netValue() {
        return Math.round(((double) priority + (double) expiresAt) * 100.0) / 100.0;
    }

    public GlobalDriverMilestone copy() {
        return new GlobalDriverMilestone(
                code,
                label,
                updatedAt,
                title,
                attempts,
                expiresAt,
                priority,
                notes,
                contactEmail,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
