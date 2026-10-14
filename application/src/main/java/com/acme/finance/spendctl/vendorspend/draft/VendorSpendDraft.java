package com.acme.finance.spendctl.vendorspend.draft;

import com.acme.finance.kit.text.Text;

/** The record of a vendor spend draft and its current status. */
public final class VendorSpendDraft {
    private final String code;
    private String title;
    private final double weight;
    private int retries;
    private final double interestRate;
    private final double threshold;
    private final boolean approved;
    private final double approvalLimit;
    private String externalRef;
    private VendorSpendDraftStatus status;

    public VendorSpendDraft(
            String code,
            String title,
            double weight,
            int retries,
            double interestRate,
            double threshold,
            boolean approved,
            double approvalLimit,
            String externalRef,
            VendorSpendDraftStatus status) {
        this.code = code;
        this.title = title;
        this.weight = weight;
        this.retries = retries;
        this.interestRate = interestRate;
        this.threshold = threshold;
        this.approved = approved;
        this.approvalLimit = approvalLimit;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getWeight() {
        return weight;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getThreshold() {
        return threshold;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public VendorSpendDraftStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendDraftStatus status) {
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

    public boolean canMoveTo(VendorSpendDraftStatus next) {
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
                return next == VendorSpendDraftStatus.RUNNING || next == VendorSpendDraftStatus.FAILED;
            }
            case RUNNING -> {
                return next == VendorSpendDraftStatus.DONE;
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

    public void moveTo(VendorSpendDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netTotal() {
        return Math.round(weight * (double) retries * 100.0) / 100.0;
    }

    public VendorSpendDraft copy() {
        return new VendorSpendDraft(
                code,
                title,
                weight,
                retries,
                interestRate,
                threshold,
                approved,
                approvalLimit,
                externalRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
