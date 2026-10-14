package com.acme.finance.credit.creditline.audit;

import com.acme.finance.kit.text.Text;

/** A batched credit line audit. Its code is unique within a tenant. */
public final class BatchedCreditLineAudit {
    private String code;
    private final String label;
    private double discount;
    private double cost;
    private String phone;
    private final String externalRef;
    private int retries;
    private BatchedCreditLineAuditStatus status;

    public BatchedCreditLineAudit(
            String code,
            String label,
            double discount,
            double cost,
            String phone,
            String externalRef,
            int retries,
            BatchedCreditLineAuditStatus status) {
        this.code = code;
        this.label = label;
        this.discount = discount;
        this.cost = cost;
        this.phone = phone;
        this.externalRef = externalRef;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public BatchedCreditLineAuditStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedCreditLineAuditStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedCreditLineAuditStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == BatchedCreditLineAuditStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == BatchedCreditLineAuditStatus.SUSPENDED || next == BatchedCreditLineAuditStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == BatchedCreditLineAuditStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(BatchedCreditLineAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched credit line audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "batched credit line audit", code);
    }

    public double projectedExposure() {
        return Math.round(cost * (double) retries * 100.0) / 100.0;
    }

    public BatchedCreditLineAudit copy() {
        return new BatchedCreditLineAudit(code, label, discount, cost, phone, externalRef, retries, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
