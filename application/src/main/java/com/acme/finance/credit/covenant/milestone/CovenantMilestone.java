package com.acme.finance.credit.covenant.milestone;

import com.acme.finance.kit.text.Text;

/** A covenant milestone. Its code is unique within a tenant. */
public final class CovenantMilestone {
    private String code;
    private String label;
    private final int quantity;
    private String notes;
    private String summary;
    private int valueDate;
    private final boolean visible;
    private int endsAt;
    private final String title;
    private CovenantMilestoneStatus status;

    public CovenantMilestone(
            String code,
            String label,
            int quantity,
            String notes,
            String summary,
            int valueDate,
            boolean visible,
            int endsAt,
            String title,
            CovenantMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.quantity = quantity;
        this.notes = notes;
        this.summary = summary;
        this.valueDate = valueDate;
        this.visible = visible;
        this.endsAt = endsAt;
        this.title = title;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getTitle() {
        return title;
    }

    public CovenantMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantMilestoneStatus status) {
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

    public boolean canMoveTo(CovenantMilestoneStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == CovenantMilestoneStatus.ACTIVE;
            }
            case PENDING -> {
                return next == CovenantMilestoneStatus.SUSPENDED;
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

    public void moveTo(CovenantMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "covenant milestone", code);
    }

    public double weightedExposure() {
        return Math.round((double) endsAt * (double) quantity * 100.0) / 100.0;
    }

    public CovenantMilestone copy() {
        return new CovenantMilestone(code, label, quantity, notes, summary, valueDate, visible, endsAt, title, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
