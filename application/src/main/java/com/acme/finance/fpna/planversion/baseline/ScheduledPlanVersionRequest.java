package com.acme.finance.fpna.planversion.baseline;

import com.acme.finance.kit.text.Text;

/** One scheduled plan version request, with what the planners need to act on it. */
public final class ScheduledPlanVersionRequest {
    private String code;
    private String title;
    private final double approvalLimit;
    private final double principal;
    private String ledgerCode;
    private final String ownerId;
    private final String source;
    private final String country;
    private final double amount;
    private double discount;
    private ScheduledPlanVersionRequestStatus status;

    public ScheduledPlanVersionRequest(
            String code,
            String title,
            double approvalLimit,
            double principal,
            String ledgerCode,
            String ownerId,
            String source,
            String country,
            double amount,
            double discount,
            ScheduledPlanVersionRequestStatus status) {
        this.code = code;
        this.title = title;
        this.approvalLimit = approvalLimit;
        this.principal = principal;
        this.ledgerCode = ledgerCode;
        this.ownerId = ownerId;
        this.source = source;
        this.country = country;
        this.amount = amount;
        this.discount = discount;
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

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getSource() {
        return source;
    }

    public String getCountry() {
        return country;
    }

    public double getAmount() {
        return amount;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public ScheduledPlanVersionRequestStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledPlanVersionRequestStatus status) {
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

    public boolean canMoveTo(ScheduledPlanVersionRequestStatus next) {
        switch (status) {
            case NEW -> {
                return next == ScheduledPlanVersionRequestStatus.RUNNING || next == ScheduledPlanVersionRequestStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == ScheduledPlanVersionRequestStatus.FAILED;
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

    public void moveTo(ScheduledPlanVersionRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled plan version request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double netExposure() {
        return Math.round((principal - discount) * 100.0) / 100.0;
    }

    public ScheduledPlanVersionRequest copy() {
        return new ScheduledPlanVersionRequest(
                code,
                title,
                approvalLimit,
                principal,
                ledgerCode,
                ownerId,
                source,
                country,
                amount,
                discount,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
