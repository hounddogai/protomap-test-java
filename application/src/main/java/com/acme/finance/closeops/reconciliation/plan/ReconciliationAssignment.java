package com.acme.finance.closeops.reconciliation.plan;

import com.acme.finance.kit.text.Text;

/** A reconciliation assignment as the reconciliation team keeps it. */
public final class ReconciliationAssignment {
    private String code;
    private String name;
    private final String title;
    private String summary;
    private double fxRate;
    private final String description;
    private ReconciliationAssignmentStatus status;

    public ReconciliationAssignment(
            String code,
            String name,
            String title,
            String summary,
            double fxRate,
            String description,
            ReconciliationAssignmentStatus status) {
        this.code = code;
        this.name = name;
        this.title = title;
        this.summary = summary;
        this.fxRate = fxRate;
        this.description = description;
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

    public String getTitle() {
        return title;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public String getDescription() {
        return description;
    }

    public ReconciliationAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationAssignmentStatus status) {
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

    public boolean canMoveTo(ReconciliationAssignmentStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == ReconciliationAssignmentStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                return next == ReconciliationAssignmentStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ReconciliationAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "reconciliation assignment", code);
    }

    public double measuredValue() {
        return fxRate;
    }

    public ReconciliationAssignment copy() {
        return new ReconciliationAssignment(code, name, title, summary, fxRate, description, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
