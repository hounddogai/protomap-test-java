package com.acme.finance.spendctl.vendorspend.audit;

import com.acme.finance.kit.text.Text;

/** A vendor spend audit. Its code is unique within a tenant. */
public final class VendorSpendAudit {
    private final String code;
    private final String name;
    private String costCenter;
    private final double weight;
    private String ownerId;
    private int updatedAt;
    private final String summary;
    private int durationMinutes;
    private VendorSpendAuditStatus status;

    public VendorSpendAudit(
            String code,
            String name,
            String costCenter,
            double weight,
            String ownerId,
            int updatedAt,
            String summary,
            int durationMinutes,
            VendorSpendAuditStatus status) {
        this.code = code;
        this.name = name;
        this.costCenter = costCenter;
        this.weight = weight;
        this.ownerId = ownerId;
        this.updatedAt = updatedAt;
        this.summary = summary;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public double getWeight() {
        return weight;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getSummary() {
        return summary;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public VendorSpendAuditStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendAuditStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(VendorSpendAuditStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == VendorSpendAuditStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(VendorSpendAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "vendor spend audit", code);
    }

    public double projectedVolume() {
        return Math.round((weight + (double) updatedAt) * 100.0) / 100.0;
    }

    public VendorSpendAudit copy() {
        return new VendorSpendAudit(
                code,
                name,
                costCenter,
                weight,
                ownerId,
                updatedAt,
                summary,
                durationMinutes,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
