package com.acme.finance.regreport.submission.reservation;

import com.acme.finance.kit.text.Text;

/** A submission group as the submission team keeps it. */
public final class SubmissionGroup {
    private String code;
    private final String name;
    private String notes;
    private final double weight;
    private String label;
    private final String source;
    private SubmissionGroupStatus status;

    public SubmissionGroup(
            String code,
            String name,
            String notes,
            double weight,
            String label,
            String source,
            SubmissionGroupStatus status) {
        this.code = code;
        this.name = name;
        this.notes = notes;
        this.weight = weight;
        this.label = label;
        this.source = source;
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

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public double getWeight() {
        return weight;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getSource() {
        return source;
    }

    public SubmissionGroupStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionGroupStatus status) {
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

    public boolean canMoveTo(SubmissionGroupStatus next) {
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
                return next == SubmissionGroupStatus.PUBLISHED || next == SubmissionGroupStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SubmissionGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "submission group", code);
    }

    public double measuredValue() {
        return weight;
    }

    public SubmissionGroup copy() {
        return new SubmissionGroup(code, name, notes, weight, label, source, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
