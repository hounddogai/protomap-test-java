package com.acme.finance.spendctl.approvalchain.request;

import com.acme.finance.kit.text.Text;

/** One approval chain schedule, with what the planners need to act on it. */
public final class ApprovalChainSchedule {
    private String code;
    private String title;
    private String ledgerCode;
    private final double rate;
    private String entityCode;
    private ApprovalChainScheduleStatus status;

    public ApprovalChainSchedule(
            String code,
            String title,
            String ledgerCode,
            double rate,
            String entityCode,
            ApprovalChainScheduleStatus status) {
        this.code = code;
        this.title = title;
        this.ledgerCode = ledgerCode;
        this.rate = rate;
        this.entityCode = entityCode;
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

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public double getRate() {
        return rate;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public ApprovalChainScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainScheduleStatus status) {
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

    public boolean canMoveTo(ApprovalChainScheduleStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == ApprovalChainScheduleStatus.ARCHIVED;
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

    public void moveTo(ApprovalChainScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double measuredValue() {
        return rate;
    }

    public ApprovalChainSchedule copy() {
        return new ApprovalChainSchedule(code, title, ledgerCode, rate, entityCode, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
