package com.acme.finance.taxops.filing.filingclaim;

import com.acme.finance.kit.text.Text;

/** A rolling filing claim. Its code is unique within a tenant. */
public final class RollingFilingClaim {
    private final String code;
    private String label;
    private int expiresAt;
    private String costCenter;
    private final int createdAt;
    private RollingFilingClaimStatus status;

    public RollingFilingClaim(
            String code,
            String label,
            int expiresAt,
            String costCenter,
            int createdAt,
            RollingFilingClaimStatus status) {
        this.code = code;
        this.label = label;
        this.expiresAt = expiresAt;
        this.costCenter = costCenter;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public RollingFilingClaimStatus getStatus() {
        return status;
    }

    public void setStatus(RollingFilingClaimStatus status) {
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

    public boolean canMoveTo(RollingFilingClaimStatus next) {
        switch (status) {
            case NEW -> {
                return next == RollingFilingClaimStatus.QUEUED || next == RollingFilingClaimStatus.RUNNING;
            }
            case QUEUED -> {
                return next == RollingFilingClaimStatus.RUNNING || next == RollingFilingClaimStatus.DONE;
            }
            case RUNNING -> {
                return next == RollingFilingClaimStatus.DONE;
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

    public void moveTo(RollingFilingClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling filing claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveExposure() {
        return Math.round(((double) createdAt - (double) expiresAt) * 100.0) / 100.0;
    }

    public RollingFilingClaim copy() {
        return new RollingFilingClaim(code, label, expiresAt, costCenter, createdAt, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
