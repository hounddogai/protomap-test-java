package com.acme.finance.fpna.scenario.template;

import com.acme.finance.kit.text.Text;

/** A scenario schedule. Its code is unique within a tenant. */
public final class ScenarioSchedule {
    private String code;
    private String title;
    private String category;
    private String notes;
    private final int sequence;
    private final int priority;
    private ScenarioScheduleStatus status;

    public ScenarioSchedule(
            String code,
            String title,
            String category,
            String notes,
            int sequence,
            int priority,
            ScenarioScheduleStatus status) {
        this.code = code;
        this.title = title;
        this.category = category;
        this.notes = notes;
        this.sequence = sequence;
        this.priority = priority;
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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getSequence() {
        return sequence;
    }

    public int getPriority() {
        return priority;
    }

    public ScenarioScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioScheduleStatus status) {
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

    public boolean canMoveTo(ScenarioScheduleStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == ScenarioScheduleStatus.REJECTED;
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

    public void moveTo(ScenarioScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double effectiveExposure() {
        return Math.round(((double) sequence - (double) priority) * 100.0) / 100.0;
    }

    public ScenarioSchedule copy() {
        return new ScenarioSchedule(code, title, category, notes, sequence, priority, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
