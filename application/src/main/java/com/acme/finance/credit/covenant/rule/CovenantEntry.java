package com.acme.finance.credit.covenant.rule;

import com.acme.finance.kit.text.Text;

/** One covenant entry, with what the planners need to act on it. */
public final class CovenantEntry {
    private final String code;
    private final String label;
    private final String source;
    private final double minimum;
    private int revision;
    private CovenantEntryStatus status;

    public CovenantEntry(
            String code,
            String label,
            String source,
            double minimum,
            int revision,
            CovenantEntryStatus status) {
        this.code = code;
        this.label = label;
        this.source = source;
        this.minimum = minimum;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSource() {
        return source;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public CovenantEntryStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantEntryStatus status) {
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

    public boolean canMoveTo(CovenantEntryStatus next) {
        switch (status) {
            case CREATED -> {
                return next == CovenantEntryStatus.VALIDATED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == CovenantEntryStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(CovenantEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveExposure() {
        return Math.round(minimum * (double) revision * 100.0) / 100.0;
    }

    public CovenantEntry copy() {
        return new CovenantEntry(code, label, source, minimum, revision, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
