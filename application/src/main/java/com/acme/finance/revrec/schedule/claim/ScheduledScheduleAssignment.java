package com.acme.finance.revrec.schedule.claim;

import com.acme.finance.kit.text.Text;

/** A scheduled schedule assignment. Its code is unique within a tenant. */
public final class ScheduledScheduleAssignment {
    private final String code;
    private final String name;
    private final String glAccount;
    private final int capacity;
    private final String source;
    private ScheduledScheduleAssignmentStatus status;

    public ScheduledScheduleAssignment(
            String code,
            String name,
            String glAccount,
            int capacity,
            String source,
            ScheduledScheduleAssignmentStatus status) {
        this.code = code;
        this.name = name;
        this.glAccount = glAccount;
        this.capacity = capacity;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getSource() {
        return source;
    }

    public ScheduledScheduleAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledScheduleAssignmentStatus status) {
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

    public boolean canMoveTo(ScheduledScheduleAssignmentStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ScheduledScheduleAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled schedule assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double measuredValue() {
        return (double) capacity;
    }

    public ScheduledScheduleAssignment copy() {
        return new ScheduledScheduleAssignment(code, name, glAccount, capacity, source, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
