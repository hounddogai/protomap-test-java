package com.acme.finance.closeops.accrual.assignment;

import com.acme.finance.kit.text.Text;

/** A accrual record. Its code is unique within a tenant. */
public final class AccrualRecord {
    private String code;
    private String title;
    private final int limit;
    private double approvalLimit;
    private final int valueDate;
    private final double score;
    private final String ledgerCode;
    private int revision;
    private AccrualRecordStatus status;

    public AccrualRecord(
            String code,
            String title,
            int limit,
            double approvalLimit,
            int valueDate,
            double score,
            String ledgerCode,
            int revision,
            AccrualRecordStatus status) {
        this.code = code;
        this.title = title;
        this.limit = limit;
        this.approvalLimit = approvalLimit;
        this.valueDate = valueDate;
        this.score = score;
        this.ledgerCode = ledgerCode;
        this.revision = revision;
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

    public int getLimit() {
        return limit;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getScore() {
        return score;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public AccrualRecordStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualRecordStatus status) {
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

    public boolean canMoveTo(AccrualRecordStatus next) {
        switch (status) {
            case OPEN -> {
                return next == AccrualRecordStatus.REOPENED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == AccrualRecordStatus.REOPENED || next == AccrualRecordStatus.ARCHIVED;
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

    public void moveTo(AccrualRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "accrual record", code);
    }

    public double projectedTotal() {
        return Math.round((score - (double) limit) * 100.0) / 100.0;
    }

    public AccrualRecord copy() {
        return new AccrualRecord(code, title, limit, approvalLimit, valueDate, score, ledgerCode, revision, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
