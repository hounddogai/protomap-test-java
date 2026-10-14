package com.acme.finance.fpna.planversion.recorditem;

import com.acme.finance.kit.text.Text;

/** The record of a plan version record and its current status. */
public final class PlanVersionRecord {
    private final String code;
    private String title;
    private String phone;
    private final double amount;
    private final int capacity;
    private final double approvalLimit;
    private int createdAt;
    private final int batchSize;
    private final int expiresAt;
    private PlanVersionRecordStatus status;

    public PlanVersionRecord(
            String code,
            String title,
            String phone,
            double amount,
            int capacity,
            double approvalLimit,
            int createdAt,
            int batchSize,
            int expiresAt,
            PlanVersionRecordStatus status) {
        this.code = code;
        this.title = title;
        this.phone = phone;
        this.amount = amount;
        this.capacity = capacity;
        this.approvalLimit = approvalLimit;
        this.createdAt = createdAt;
        this.batchSize = batchSize;
        this.expiresAt = expiresAt;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public double getAmount() {
        return amount;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public PlanVersionRecordStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionRecordStatus status) {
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

    public boolean canMoveTo(PlanVersionRecordStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == PlanVersionRecordStatus.PUBLISHED || next == PlanVersionRecordStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == PlanVersionRecordStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PlanVersionRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "plan version record", code);
    }

    public double netValue() {
        return Math.round((approvalLimit + (double) capacity) * 100.0) / 100.0;
    }

    public PlanVersionRecord copy() {
        return new PlanVersionRecord(
                code,
                title,
                phone,
                amount,
                capacity,
                approvalLimit,
                createdAt,
                batchSize,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
