package com.acme.finance.taxops.taxreturn.returnpolicy;

import com.acme.finance.kit.text.Text;

/** One lenient tax return ledger, with what the planners need to act on it. */
public final class LenientTaxReturnLedger {
    private String code;
    private final String name;
    private final int tenorDays;
    private final double approvalLimit;
    private final String reviewer;
    private String ownerId;
    private final String externalRef;
    private final boolean pinned;
    private final String summary;
    private LenientTaxReturnLedgerStatus status;

    public LenientTaxReturnLedger(
            String code,
            String name,
            int tenorDays,
            double approvalLimit,
            String reviewer,
            String ownerId,
            String externalRef,
            boolean pinned,
            String summary,
            LenientTaxReturnLedgerStatus status) {
        this.code = code;
        this.name = name;
        this.tenorDays = tenorDays;
        this.approvalLimit = approvalLimit;
        this.reviewer = reviewer;
        this.ownerId = ownerId;
        this.externalRef = externalRef;
        this.pinned = pinned;
        this.summary = summary;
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

    public int getTenorDays() {
        return tenorDays;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getSummary() {
        return summary;
    }

    public LenientTaxReturnLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(LenientTaxReturnLedgerStatus status) {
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

    public boolean canMoveTo(LenientTaxReturnLedgerStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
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

    public void moveTo(LenientTaxReturnLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient tax return ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double netExposure() {
        return Math.round((double) tenorDays * approvalLimit * 100.0) / 100.0;
    }

    public LenientTaxReturnLedger copy() {
        return new LenientTaxReturnLedger(
                code,
                name,
                tenorDays,
                approvalLimit,
                reviewer,
                ownerId,
                externalRef,
                pinned,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
