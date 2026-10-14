package com.acme.finance.regreport.filing.filingcheckpoint;

import com.acme.finance.kit.text.Text;

/** A capped filing assignment. Its code is unique within a tenant. */
public final class CappedFilingAssignment {
    private final String code;
    private final String name;
    private int version;
    private final double rate;
    private final String segment;
    private final String source;
    private final int valueDate;
    private final String entityCode;
    private final double amount;
    private CappedFilingAssignmentStatus status;

    public CappedFilingAssignment(
            String code,
            String name,
            int version,
            double rate,
            String segment,
            String source,
            int valueDate,
            String entityCode,
            double amount,
            CappedFilingAssignmentStatus status) {
        this.code = code;
        this.name = name;
        this.version = version;
        this.rate = rate;
        this.segment = segment;
        this.source = source;
        this.valueDate = valueDate;
        this.entityCode = entityCode;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getRate() {
        return rate;
    }

    public String getSegment() {
        return segment;
    }

    public String getSource() {
        return source;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getAmount() {
        return amount;
    }

    public CappedFilingAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(CappedFilingAssignmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedFilingAssignmentStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == CappedFilingAssignmentStatus.RUNNING || next == CappedFilingAssignmentStatus.DONE;
            }
            case RUNNING -> {
                return next == CappedFilingAssignmentStatus.DONE;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedFilingAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped filing assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netExposure() {
        return Math.round((rate - (double) valueDate) * 100.0) / 100.0;
    }

    public CappedFilingAssignment copy() {
        return new CappedFilingAssignment(
                code,
                name,
                version,
                rate,
                segment,
                source,
                valueDate,
                entityCode,
                amount,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
