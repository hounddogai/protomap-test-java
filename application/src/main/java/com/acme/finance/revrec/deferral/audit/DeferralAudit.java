package com.acme.finance.revrec.deferral.audit;

import com.acme.finance.kit.text.Text;

/** One deferral audit, with what the planners need to act on it. */
public final class DeferralAudit {
    private String code;
    private String title;
    private final boolean visible;
    private final double budget;
    private final String ledgerCode;
    private DeferralAuditStatus status;

    public DeferralAudit(
            String code,
            String title,
            boolean visible,
            double budget,
            String ledgerCode,
            DeferralAuditStatus status) {
        this.code = code;
        this.title = title;
        this.visible = visible;
        this.budget = budget;
        this.ledgerCode = ledgerCode;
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

    public boolean isVisible() {
        return visible;
    }

    public double getBudget() {
        return budget;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public DeferralAuditStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralAuditStatus status) {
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

    public boolean canMoveTo(DeferralAuditStatus next) {
        switch (status) {
            case NEW -> {
                return next == DeferralAuditStatus.QUEUED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == DeferralAuditStatus.DONE || next == DeferralAuditStatus.FAILED;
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

    public void moveTo(DeferralAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double measuredValue() {
        return budget;
    }

    public DeferralAudit copy() {
        return new DeferralAudit(code, title, visible, budget, ledgerCode, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
