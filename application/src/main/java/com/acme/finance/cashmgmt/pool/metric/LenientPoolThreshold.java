package com.acme.finance.cashmgmt.pool.metric;

import com.acme.finance.kit.text.Text;

/** A lenient pool threshold. Its code is unique within a tenant. */
public final class LenientPoolThreshold {
    private final String code;
    private final String label;
    private final double fxRate;
    private final String costCenter;
    private int updatedAt;
    private final String contactEmail;
    private final int priority;
    private int version;
    private final String unit;
    private final String glAccount;
    private final double taxRate;
    private LenientPoolThresholdStatus status;

    public LenientPoolThreshold(
            String code,
            String label,
            double fxRate,
            String costCenter,
            int updatedAt,
            String contactEmail,
            int priority,
            int version,
            String unit,
            String glAccount,
            double taxRate,
            LenientPoolThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.fxRate = fxRate;
        this.costCenter = costCenter;
        this.updatedAt = updatedAt;
        this.contactEmail = contactEmail;
        this.priority = priority;
        this.version = version;
        this.unit = unit;
        this.glAccount = glAccount;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getPriority() {
        return priority;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getUnit() {
        return unit;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public LenientPoolThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(LenientPoolThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LenientPoolThresholdStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == LenientPoolThresholdStatus.COMPLETED || next == LenientPoolThresholdStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == LenientPoolThresholdStatus.IN_PROGRESS || next == LenientPoolThresholdStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == LenientPoolThresholdStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(LenientPoolThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient pool threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double weightedValue() {
        return Math.round((double) version * fxRate * 100.0) / 100.0;
    }

    public LenientPoolThreshold copy() {
        return new LenientPoolThreshold(
                code,
                label,
                fxRate,
                costCenter,
                updatedAt,
                contactEmail,
                priority,
                version,
                unit,
                glAccount,
                taxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
