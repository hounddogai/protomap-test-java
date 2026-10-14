package com.acme.finance.spendctl.policybreach.overrideitem;

import com.acme.finance.kit.text.Text;

/** One policy breach cycle, with what the planners need to act on it. */
public final class PolicyBreachCycle {
    private final String code;
    private final String title;
    private final int sequence;
    private final int priority;
    private final boolean visible;
    private final String contactEmail;
    private final String notes;
    private PolicyBreachCycleStatus status;

    public PolicyBreachCycle(
            String code,
            String title,
            int sequence,
            int priority,
            boolean visible,
            String contactEmail,
            String notes,
            PolicyBreachCycleStatus status) {
        this.code = code;
        this.title = title;
        this.sequence = sequence;
        this.priority = priority;
        this.visible = visible;
        this.contactEmail = contactEmail;
        this.notes = notes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getSequence() {
        return sequence;
    }

    public int getPriority() {
        return priority;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getNotes() {
        return notes;
    }

    public PolicyBreachCycleStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachCycleStatus status) {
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

    public boolean canMoveTo(PolicyBreachCycleStatus next) {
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
                return next == PolicyBreachCycleStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == PolicyBreachCycleStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PolicyBreachCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "policy breach cycle", code);
    }

    public double adjustedVolume() {
        return Math.round(((double) priority + (double) sequence) * 100.0) / 100.0;
    }

    public PolicyBreachCycle copy() {
        return new PolicyBreachCycle(code, title, sequence, priority, visible, contactEmail, notes, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
