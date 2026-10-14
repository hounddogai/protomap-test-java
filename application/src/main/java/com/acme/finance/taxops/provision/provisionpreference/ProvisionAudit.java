package com.acme.finance.taxops.provision.provisionpreference;

import com.acme.finance.kit.text.Text;

/** One provision audit, with what the planners need to act on it. */
public final class ProvisionAudit {
    private final String code;
    private final String label;
    private int updatedAt;
    private final String ownerId;
    private final boolean pinned;
    private final String fiscalPeriod;
    private final double exposure;
    private final String checksum;
    private ProvisionAuditStatus status;

    public ProvisionAudit(
            String code,
            String label,
            int updatedAt,
            String ownerId,
            boolean pinned,
            String fiscalPeriod,
            double exposure,
            String checksum,
            ProvisionAuditStatus status) {
        this.code = code;
        this.label = label;
        this.updatedAt = updatedAt;
        this.ownerId = ownerId;
        this.pinned = pinned;
        this.fiscalPeriod = fiscalPeriod;
        this.exposure = exposure;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getExposure() {
        return exposure;
    }

    public String getChecksum() {
        return checksum;
    }

    public ProvisionAuditStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionAuditStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ProvisionAuditStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == ProvisionAuditStatus.REOPENED || next == ProvisionAuditStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == ProvisionAuditStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ProvisionAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "provision audit", code);
    }

    public double weightedExposure() {
        return Math.round(exposure * (double) updatedAt * 100.0) / 100.0;
    }

    public ProvisionAudit copy() {
        return new ProvisionAudit(code, label, updatedAt, ownerId, pinned, fiscalPeriod, exposure, checksum, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
