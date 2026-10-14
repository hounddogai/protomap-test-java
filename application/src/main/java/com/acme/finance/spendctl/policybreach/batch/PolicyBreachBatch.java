package com.acme.finance.spendctl.policybreach.batch;

import com.acme.finance.kit.text.Text;

/** A policy breach batch. Its code is unique within a tenant. */
public final class PolicyBreachBatch {
    private final String code;
    private String name;
    private double principal;
    private final double exposure;
    private String ownerId;
    private int expiresAt;
    private double approvalLimit;
    private final int quantity;
    private final double floorValue;
    private final String entityCode;
    private PolicyBreachBatchStatus status;

    public PolicyBreachBatch(
            String code,
            String name,
            double principal,
            double exposure,
            String ownerId,
            int expiresAt,
            double approvalLimit,
            int quantity,
            double floorValue,
            String entityCode,
            PolicyBreachBatchStatus status) {
        this.code = code;
        this.name = name;
        this.principal = principal;
        this.exposure = exposure;
        this.ownerId = ownerId;
        this.expiresAt = expiresAt;
        this.approvalLimit = approvalLimit;
        this.quantity = quantity;
        this.floorValue = floorValue;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public double getExposure() {
        return exposure;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public PolicyBreachBatchStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachBatchStatus status) {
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

    public boolean canMoveTo(PolicyBreachBatchStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PolicyBreachBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedVolume() {
        return Math.round((floorValue + (double) quantity) * 100.0) / 100.0;
    }

    public PolicyBreachBatch copy() {
        return new PolicyBreachBatch(
                code,
                name,
                principal,
                exposure,
                ownerId,
                expiresAt,
                approvalLimit,
                quantity,
                floorValue,
                entityCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
