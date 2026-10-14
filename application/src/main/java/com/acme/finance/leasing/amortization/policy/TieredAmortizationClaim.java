package com.acme.finance.leasing.amortization.policy;

import com.acme.finance.kit.text.Text;

/** A tiered amortization claim. Its code is unique within a tenant. */
public final class TieredAmortizationClaim {
    private String code;
    private String title;
    private final String contactEmail;
    private int windowDays;
    private final int valueDate;
    private String name;
    private int endsAt;
    private double approvalLimit;
    private TieredAmortizationClaimStatus status;

    public TieredAmortizationClaim(
            String code,
            String title,
            String contactEmail,
            int windowDays,
            int valueDate,
            String name,
            int endsAt,
            double approvalLimit,
            TieredAmortizationClaimStatus status) {
        this.code = code;
        this.title = title;
        this.contactEmail = contactEmail;
        this.windowDays = windowDays;
        this.valueDate = valueDate;
        this.name = name;
        this.endsAt = endsAt;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public TieredAmortizationClaimStatus getStatus() {
        return status;
    }

    public void setStatus(TieredAmortizationClaimStatus status) {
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

    public boolean canMoveTo(TieredAmortizationClaimStatus next) {
        switch (status) {
            case NEW -> {
                return next == TieredAmortizationClaimStatus.FAILED;
            }
            case QUEUED -> {
                return next == TieredAmortizationClaimStatus.FAILED;
            }
            case RUNNING -> {
                return next == TieredAmortizationClaimStatus.DONE || next == TieredAmortizationClaimStatus.FAILED;
            }
            case DONE -> {
                return next == TieredAmortizationClaimStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(TieredAmortizationClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered amortization claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "tiered amortization claim", code);
    }

    public double weightedExposure() {
        return Math.round(((double) windowDays + (double) valueDate) * 100.0) / 100.0;
    }

    public TieredAmortizationClaim copy() {
        return new TieredAmortizationClaim(
                code,
                title,
                contactEmail,
                windowDays,
                valueDate,
                name,
                endsAt,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
