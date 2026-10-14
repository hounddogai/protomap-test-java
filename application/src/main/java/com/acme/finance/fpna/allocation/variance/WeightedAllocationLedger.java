package com.acme.finance.fpna.allocation.variance;

import com.acme.finance.kit.text.Text;

/** A weighted allocation ledger. Its code is unique within a tenant. */
public final class WeightedAllocationLedger {
    private String code;
    private String title;
    private final double ratio;
    private final double approvalLimit;
    private String contactEmail;
    private WeightedAllocationLedgerStatus status;

    public WeightedAllocationLedger(
            String code,
            String title,
            double ratio,
            double approvalLimit,
            String contactEmail,
            WeightedAllocationLedgerStatus status) {
        this.code = code;
        this.title = title;
        this.ratio = ratio;
        this.approvalLimit = approvalLimit;
        this.contactEmail = contactEmail;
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

    public double getRatio() {
        return ratio;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public WeightedAllocationLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedAllocationLedgerStatus status) {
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

    public boolean canMoveTo(WeightedAllocationLedgerStatus next) {
        switch (status) {
            case CREATED -> {
                return next == WeightedAllocationLedgerStatus.PUBLISHED || next == WeightedAllocationLedgerStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == WeightedAllocationLedgerStatus.PUBLISHED || next == WeightedAllocationLedgerStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == WeightedAllocationLedgerStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(WeightedAllocationLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted allocation ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedLoad() {
        return Math.round(ratio * approvalLimit * 100.0) / 100.0;
    }

    public WeightedAllocationLedger copy() {
        return new WeightedAllocationLedger(code, title, ratio, approvalLimit, contactEmail, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
