package com.acme.finance.closeops.accrual.ledger;

import com.acme.finance.kit.text.Text;

/** One accrual ledger, with what the planners need to act on it. */
public final class AccrualLedger {
    private String code;
    private final String title;
    private final int tenorDays;
    private final boolean active;
    private final double fxRate;
    private String name;
    private final boolean approved;
    private int revision;
    private final int retries;
    private final double approvalLimit;
    private AccrualLedgerStatus status;

    public AccrualLedger(
            String code,
            String title,
            int tenorDays,
            boolean active,
            double fxRate,
            String name,
            boolean approved,
            int revision,
            int retries,
            double approvalLimit,
            AccrualLedgerStatus status) {
        this.code = code;
        this.title = title;
        this.tenorDays = tenorDays;
        this.active = active;
        this.fxRate = fxRate;
        this.name = name;
        this.approved = approved;
        this.revision = revision;
        this.retries = retries;
        this.approvalLimit = approvalLimit;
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

    public int getTenorDays() {
        return tenorDays;
    }

    public boolean isActive() {
        return active;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getRetries() {
        return retries;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public AccrualLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualLedgerStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AccrualLedgerStatus next) {
        switch (status) {
            case IDLE -> {
                return next == AccrualLedgerStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == AccrualLedgerStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(AccrualLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveVolume() {
        return Math.round((double) revision * approvalLimit * 100.0) / 100.0;
    }

    public AccrualLedger copy() {
        return new AccrualLedger(
                code,
                title,
                tenorDays,
                active,
                fxRate,
                name,
                approved,
                revision,
                retries,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
