package com.acme.finance.leasing.rightofuse.segment;

import com.acme.finance.kit.text.Text;

/** A right of use assignment as the right of use team keeps it. */
public final class RightOfUseAssignment {
    private String code;
    private final String name;
    private final int sequence;
    private final int limit;
    private String summary;
    private final double margin;
    private String source;
    private final String notes;
    private RightOfUseAssignmentStatus status;

    public RightOfUseAssignment(
            String code,
            String name,
            int sequence,
            int limit,
            String summary,
            double margin,
            String source,
            String notes,
            RightOfUseAssignmentStatus status) {
        this.code = code;
        this.name = name;
        this.sequence = sequence;
        this.limit = limit;
        this.summary = summary;
        this.margin = margin;
        this.source = source;
        this.notes = notes;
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

    public int getSequence() {
        return sequence;
    }

    public int getLimit() {
        return limit;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public double getMargin() {
        return margin;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getNotes() {
        return notes;
    }

    public RightOfUseAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseAssignmentStatus status) {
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

    public boolean canMoveTo(RightOfUseAssignmentStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == RightOfUseAssignmentStatus.SUSPENDED || next == RightOfUseAssignmentStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == RightOfUseAssignmentStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(RightOfUseAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveExposure() {
        return Math.round((double) sequence * (double) limit * 100.0) / 100.0;
    }

    public RightOfUseAssignment copy() {
        return new RightOfUseAssignment(code, name, sequence, limit, summary, margin, source, notes, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
