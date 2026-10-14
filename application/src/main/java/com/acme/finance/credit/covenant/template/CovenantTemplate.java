package com.acme.finance.credit.covenant.template;

import com.acme.finance.kit.text.Text;

/** One covenant template, with what the planners need to act on it. */
public final class CovenantTemplate {
    private final String code;
    private final String label;
    private final boolean approved;
    private final String category;
    private final boolean archived;
    private final boolean pinned;
    private final int sequence;
    private final int graceDays;
    private final String entityCode;
    private CovenantTemplateStatus status;

    public CovenantTemplate(
            String code,
            String label,
            boolean approved,
            String category,
            boolean archived,
            boolean pinned,
            int sequence,
            int graceDays,
            String entityCode,
            CovenantTemplateStatus status) {
        this.code = code;
        this.label = label;
        this.approved = approved;
        this.category = category;
        this.archived = archived;
        this.pinned = pinned;
        this.sequence = sequence;
        this.graceDays = graceDays;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getCategory() {
        return category;
    }

    public boolean isArchived() {
        return archived;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getSequence() {
        return sequence;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public CovenantTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantTemplateStatus status) {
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

    public boolean canMoveTo(CovenantTemplateStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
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

    public void moveTo(CovenantTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "covenant template", code);
    }

    public double netVolume() {
        return Math.round(((double) sequence - (double) graceDays) * 100.0) / 100.0;
    }

    public CovenantTemplate copy() {
        return new CovenantTemplate(
                code,
                label,
                approved,
                category,
                archived,
                pinned,
                sequence,
                graceDays,
                entityCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
