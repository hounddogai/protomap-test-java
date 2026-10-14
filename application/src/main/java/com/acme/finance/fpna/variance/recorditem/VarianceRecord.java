package com.acme.finance.fpna.variance.recorditem;

import com.acme.finance.kit.text.Text;

/** A variance record. Its code is unique within a tenant. */
public final class VarianceRecord {
    private final String code;
    private final String label;
    private final double exposure;
    private final double approvalLimit;
    private final double weight;
    private final double minimum;
    private int createdAt;
    private final int limit;
    private final double floorValue;
    private final String glAccount;
    private VarianceRecordStatus status;

    public VarianceRecord(
            String code,
            String label,
            double exposure,
            double approvalLimit,
            double weight,
            double minimum,
            int createdAt,
            int limit,
            double floorValue,
            String glAccount,
            VarianceRecordStatus status) {
        this.code = code;
        this.label = label;
        this.exposure = exposure;
        this.approvalLimit = approvalLimit;
        this.weight = weight;
        this.minimum = minimum;
        this.createdAt = createdAt;
        this.limit = limit;
        this.floorValue = floorValue;
        this.glAccount = glAccount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getExposure() {
        return exposure;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getWeight() {
        return weight;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getLimit() {
        return limit;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public VarianceRecordStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceRecordStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(VarianceRecordStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == VarianceRecordStatus.REVOKED || next == VarianceRecordStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == VarianceRecordStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(VarianceRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netValue() {
        return Math.round(weight * floorValue * 100.0) / 100.0;
    }

    public VarianceRecord copy() {
        return new VarianceRecord(
                code,
                label,
                exposure,
                approvalLimit,
                weight,
                minimum,
                createdAt,
                limit,
                floorValue,
                glAccount,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
