package com.acme.finance.credit.collateral.manifest;

import com.acme.finance.kit.text.Text;

/** A capped collateral manifest. Its code is unique within a tenant. */
public final class CappedCollateralManifest {
    private final String code;
    private final String label;
    private final boolean pinned;
    private final int attempts;
    private String ledgerCode;
    private final String entityCode;
    private double rate;
    private int expiresAt;
    private CappedCollateralManifestStatus status;

    public CappedCollateralManifest(
            String code,
            String label,
            boolean pinned,
            int attempts,
            String ledgerCode,
            String entityCode,
            double rate,
            int expiresAt,
            CappedCollateralManifestStatus status) {
        this.code = code;
        this.label = label;
        this.pinned = pinned;
        this.attempts = attempts;
        this.ledgerCode = ledgerCode;
        this.entityCode = entityCode;
        this.rate = rate;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public CappedCollateralManifestStatus getStatus() {
        return status;
    }

    public void setStatus(CappedCollateralManifestStatus status) {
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

    public boolean canMoveTo(CappedCollateralManifestStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == CappedCollateralManifestStatus.SCHEDULED;
            }
            case SCHEDULED -> {
                return next == CappedCollateralManifestStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedCollateralManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped collateral manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netTotal() {
        return Math.round(((double) expiresAt + rate) * 100.0) / 100.0;
    }

    public CappedCollateralManifest copy() {
        return new CappedCollateralManifest(
                code,
                label,
                pinned,
                attempts,
                ledgerCode,
                entityCode,
                rate,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
