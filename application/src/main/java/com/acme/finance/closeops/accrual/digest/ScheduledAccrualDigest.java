package com.acme.finance.closeops.accrual.digest;

import com.acme.finance.kit.text.Text;

/** A scheduled accrual digest as the accrual team keeps it. */
public final class ScheduledAccrualDigest {
    private final String code;
    private String label;
    private final double principal;
    private String ledgerCode;
    private int quantity;
    private final boolean archived;
    private int updatedAt;
    private ScheduledAccrualDigestStatus status;

    public ScheduledAccrualDigest(
            String code,
            String label,
            double principal,
            String ledgerCode,
            int quantity,
            boolean archived,
            int updatedAt,
            ScheduledAccrualDigestStatus status) {
        this.code = code;
        this.label = label;
        this.principal = principal;
        this.ledgerCode = ledgerCode;
        this.quantity = quantity;
        this.archived = archived;
        this.updatedAt = updatedAt;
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

    public double getPrincipal() {
        return principal;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public ScheduledAccrualDigestStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledAccrualDigestStatus status) {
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

    public boolean canMoveTo(ScheduledAccrualDigestStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ScheduledAccrualDigestStatus.REVOKED || next == ScheduledAccrualDigestStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == ScheduledAccrualDigestStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledAccrualDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled accrual digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedTotal() {
        return Math.round(((double) updatedAt + principal) * 100.0) / 100.0;
    }

    public ScheduledAccrualDigest copy() {
        return new ScheduledAccrualDigest(code, label, principal, ledgerCode, quantity, archived, updatedAt, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
